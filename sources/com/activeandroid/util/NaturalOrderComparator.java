package com.activeandroid.util;

import java.util.Comparator;

/* loaded from: classes12.dex */
public class NaturalOrderComparator implements Comparator<Object> {
    public static char charAt(String str, int i14) {
        if (i14 >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i14);
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int iCompareRight;
        String string = obj.toString();
        String string2 = obj2.toString();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            char cCharAt = charAt(string, i14);
            char cCharAt2 = charAt(string2, i15);
            int i16 = 0;
            while (true) {
                if (!Character.isSpaceChar(cCharAt) && cCharAt != '0') {
                    break;
                }
                i16 = cCharAt == '0' ? i16 + 1 : 0;
                i14++;
                cCharAt = charAt(string, i14);
            }
            int i17 = 0;
            while (true) {
                if (!Character.isSpaceChar(cCharAt2) && cCharAt2 != '0') {
                    break;
                }
                i17 = cCharAt2 == '0' ? i17 + 1 : 0;
                i15++;
                cCharAt2 = charAt(string2, i15);
            }
            if (Character.isDigit(cCharAt) && Character.isDigit(cCharAt2) && (iCompareRight = compareRight(string.substring(i14), string2.substring(i15))) != 0) {
                return iCompareRight;
            }
            if (cCharAt == 0 && cCharAt2 == 0) {
                return i16 - i17;
            }
            if (cCharAt < cCharAt2) {
                return -1;
            }
            if (cCharAt > cCharAt2) {
                return 1;
            }
            i14++;
            i15++;
        }
    }

    public int compareRight(String str, String str2) {
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            char cCharAt = charAt(str, i14);
            char cCharAt2 = charAt(str2, i15);
            if (!Character.isDigit(cCharAt) && !Character.isDigit(cCharAt2)) {
                break;
            }
            if (!Character.isDigit(cCharAt)) {
                return -1;
            }
            if (!Character.isDigit(cCharAt2)) {
                return 1;
            }
            if (cCharAt >= cCharAt2) {
                if (cCharAt <= cCharAt2) {
                    if (cCharAt == 0 && cCharAt2 == 0) {
                        break;
                    }
                } else if (i16 == 0) {
                    i16 = 1;
                }
            } else if (i16 == 0) {
                i16 = -1;
            }
            i14++;
            i15++;
        }
        return i16;
    }
}
