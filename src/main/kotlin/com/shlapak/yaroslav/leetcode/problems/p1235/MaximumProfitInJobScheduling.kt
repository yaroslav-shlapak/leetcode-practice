package com.shlapak.yaroslav.leetcode.problems.p1235

import java.util.PriorityQueue

/**
 * LeetCode 1235: Maximum Profit in Job Scheduling.
 *
 * Finds the maximum profit from non-overlapping jobs; a job may start when another ends.
 *
 * @see <a href="https://leetcode.com/problems/maximum-profit-in-job-scheduling/">Problem statement</a>
 */
class MaximumProfitInJobScheduling {
    /**
     * Incorrect greedy attempt: selects jobs in descending profit order whenever they
     * do not overlap previously selected jobs. Several smaller jobs can earn more than
     * one expensive job, so this does not solve the general problem. Inputs are unchanged.
     *
     * Time: O(n²), where n is the number of jobs.
     * Space: O(n), including jobs, selected jobs and sorting workspace.
     */
    class GreedyByProfitIncorrect {
        private data class Job(val start: Int, val end: Int, val profit: Int)

        fun jobScheduling(startTime: IntArray, endTime: IntArray, profit: IntArray): Int {
            val jobs = profit.indices.map { Job(startTime[it], endTime[it], profit[it]) }
                .sortedByDescending { it.profit }
            val selected = mutableListOf<Job>()
            var total = 0

            for (job in jobs) {
                if (selected.all { job.end <= it.start || it.end <= job.start }) {
                    selected.add(job)
                    total += job.profit
                }
            }
            return total
        }
    }

    /**
     * Sorts by end time and scans backward for the last compatible job. For each job,
     * chooses the better of skipping it or adding it to that compatible prefix's best
     * schedule. Inputs are not modified.
     *
     * Time: O(n²), where n is the number of jobs.
     * Space: O(n), including jobs, dynamic programming and sorting workspace.
     */
    class DynamicProgrammingLinearSearch {
        private data class Job(val start: Int, val end: Int, val profit: Int)

        fun jobScheduling(startTime: IntArray, endTime: IntArray, profit: IntArray): Int {
            val jobs = profit.indices.map { Job(startTime[it], endTime[it], profit[it]) }
                .sortedBy { it.end }
            val dp = IntArray(jobs.size + 1)

            for (i in jobs.indices) {
                val job = jobs[i]
                var previous = i - 1
                while (previous >= 0 && jobs[previous].end > job.start) {
                    previous--
                }
                dp[i + 1] = maxOf(dp[i], job.profit + dp[previous + 1])
            }
            return dp[jobs.size]
        }
    }

    /**
     * Sorts by end time and chooses between skipping each job and combining it with the
     * best compatible prefix, found by binary search. Inputs are not modified.
     *
     * Time: O(n log n), where n is the number of jobs.
     * Space: O(n), including jobs, dynamic programming and sorting workspace.
     */
    class DynamicProgrammingBinarySearch {
        private data class Job(val start: Int, val end: Int, val profit: Int)

        fun jobScheduling(startTime: IntArray, endTime: IntArray, profit: IntArray): Int {
            val jobs = profit.indices.map { Job(startTime[it], endTime[it], profit[it]) }
                .sortedBy { it.end }
            val dp = IntArray(jobs.size + 1)

            for (i in jobs.indices) {
                val job = jobs[i]
                var left = 0
                var right = i
                // The insertion point is the number of previous jobs ending by job.start.
                while (left < right) {
                    val mid = left + (right - left) / 2
                    if (jobs[mid].end <= job.start) left = mid + 1 else right = mid
                }
                dp[i + 1] = maxOf(dp[i], job.profit + dp[left])
            }
            return dp[jobs.size]
        }
    }

    /**
     * Processes jobs by start time, tracking the best completed schedule and keeping
     * unfinished schedules in a min-heap ordered by end time. Inputs are not modified.
     *
     * Time: O(n log n), where n is the number of jobs.
     * Space: O(n), including jobs, heap and sorting workspace.
     */
    class PriorityQueueSweep {
        private data class Job(val start: Int, val end: Int, val profit: Int)
        private data class Schedule(val end: Int, val profit: Int)

        fun jobScheduling(startTime: IntArray, endTime: IntArray, profit: IntArray): Int {
            val jobs = profit.indices.map { Job(startTime[it], endTime[it], profit[it]) }
                .sortedBy { it.start }
            val pending = PriorityQueue<Schedule>(compareBy { it.end })
            var bestFinished = 0
            var result = 0

            for (job in jobs) {
                while (pending.isNotEmpty() && pending.peek().end <= job.start) {
                    bestFinished = maxOf(bestFinished, pending.poll().profit)
                }
                val total = bestFinished + job.profit
                pending.add(Schedule(job.end, total))
                result = maxOf(result, total)
            }
            return result
        }
    }
}
