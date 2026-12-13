package com.shlapak.yaroslav.leetcode.problems.p1146

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

/** Exercises the same snapshot histories against all four [SnapshotArray] implementations. */
class SnapshotArrayTest : FreeSpec({
    val approaches: Map<String, (Int) -> Operations> = mapOf(
        "Full array copy" to { length ->
            SnapshotArray.FullArrayCopy(length).run { Operations(::set, ::snap, ::get) }
        },
        "Hash map and linear search" to { length ->
            SnapshotArray.HashMapLinearSearch(length).run { Operations(::set, ::snap, ::get) }
        },
        "Persistent segment tree" to { length ->
            SnapshotArray.PersistentSegmentTree(length).run { Operations(::set, ::snap, ::get) }
        },
        "Versioned history and binary search" to { length ->
            SnapshotArray.VersionedHistoryBinarySearch(length).run { Operations(::set, ::snap, ::get) }
        },
    )

    for ((name, create) in approaches) {
        name - {
            "reads the saved value after a later set in the problem example" {
                val array = create(3)
                array.set(0, 5)
                array.snap() shouldBe 0
                array.set(0, 6)
                array.get(0, 0) shouldBe 5
            }

            "carries values across unchanged snapshots and keeps indices independent" {
                val array = create(5)
                array.snap() shouldBe 0
                array.set(0, 5)
                array.set(0, 7)
                array.set(4, 1_000_000_000)
                array.snap() shouldBe 1
                array.snap() shouldBe 2
                array.set(4, 0)
                array.snap() shouldBe 3

                array.get(0, 0) shouldBe 0
                array.get(4, 0) shouldBe 0
                array.get(0, 1) shouldBe 7
                array.get(4, 1) shouldBe 1_000_000_000
                array.get(4, 2) shouldBe 1_000_000_000
                array.get(0, 3) shouldBe 7
                array.get(4, 3) shouldBe 0
                array.get(2, 3) shouldBe 0
            }

            "finds changes before, within, and after gaps for a one-element array" {
                val array = create(1)
                array.set(0, 11)
                array.snap() shouldBe 0
                array.snap() shouldBe 1
                array.set(0, 22)
                array.snap() shouldBe 2
                array.snap() shouldBe 3
                array.set(0, 33)
                array.snap() shouldBe 4

                (0..4).map { array.get(0, it) } shouldBe listOf(11, 11, 22, 22, 33)
            }
        }
    }
}) {
    private class Operations(
        val set: (Int, Int) -> Unit,
        val snap: () -> Int,
        val get: (Int, Int) -> Int,
    )
}
