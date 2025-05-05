package ap20212024;

import java.util.ArrayList;

public class ClubMembers {
    private ArrayList<MemberInfo> memberList;

    public ClubMembers(ArrayList<MemberInfo> memberList) {
        this.memberList = memberList;
    }

    public void addMembers(String[] names, int gradYear) {
        for (int i = 0; i < names.length; i++) {
            MemberInfo info = new MemberInfo(names[i], gradYear, true);
            memberList.add(info);
        }
    }

    public ArrayList<MemberInfo> removeMembers(int year) {
        ArrayList<MemberInfo> returnedList = new ArrayList<MemberInfo>();

        for (int i = memberList.size() - 1; i >= 0; i--) {
            MemberInfo info = memberList.get(i);
            if (info.getGradYear() <= year && info.inGoodStanding()) {
                returnedList.add(info);
            }
            if (info.getGradYear() <= year) {
                memberList.remove(i);
            }
        }

        return returnedList;
    }
}