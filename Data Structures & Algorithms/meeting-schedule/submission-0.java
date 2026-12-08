/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        intervals.sort(Comparator.comparingInt(a->a.start));
        int prevEnd = -1;
         for(Interval it: intervals){
             if(it.start<prevEnd)
               return false;
            prevEnd = it.end;
         }
         return true;
    }
}
