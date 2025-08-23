package fq3;

import bq3.C6900b;
import com.google.zxing.WriterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;

/* compiled from: Code128Writer.java */
/* renamed from: fq3.d */
/* loaded from: classes11.dex */
public final class C27890d extends AbstractC27900n {

    /* compiled from: Code128Writer.java */
    /* renamed from: fq3.d$a */
    public enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    /* renamed from: f */
    public static int m83084f(CharSequence charSequence, int i14, int i15) {
        a aVarM83085g;
        a aVarM83085g2;
        char cCharAt;
        a aVarM83085g3 = m83085g(charSequence, i14);
        a aVar = a.ONE_DIGIT;
        if (aVarM83085g3 == aVar) {
            return 100;
        }
        a aVar2 = a.UNCODABLE;
        if (aVarM83085g3 == aVar2) {
            return (i14 >= charSequence.length() || ((cCharAt = charSequence.charAt(i14)) >= ' ' && (i15 != 101 || cCharAt >= '`'))) ? 100 : 101;
        }
        if (i15 == 99) {
            return 99;
        }
        if (i15 != 100) {
            if (aVarM83085g3 == a.FNC_1) {
                aVarM83085g3 = m83085g(charSequence, i14 + 1);
            }
            return aVarM83085g3 == a.TWO_DIGITS ? 99 : 100;
        }
        a aVar3 = a.FNC_1;
        if (aVarM83085g3 == aVar3 || (aVarM83085g = m83085g(charSequence, i14 + 2)) == aVar2 || aVarM83085g == aVar) {
            return 100;
        }
        if (aVarM83085g == aVar3) {
            return m83085g(charSequence, i14 + 3) == a.TWO_DIGITS ? 99 : 100;
        }
        int i16 = i14 + 4;
        while (true) {
            aVarM83085g2 = m83085g(charSequence, i16);
            if (aVarM83085g2 != a.TWO_DIGITS) {
                break;
            }
            i16 += 2;
        }
        return aVarM83085g2 == a.ONE_DIGIT ? 100 : 99;
    }

    /* renamed from: g */
    public static a m83085g(CharSequence charSequence, int i14) {
        int length = charSequence.length();
        if (i14 >= length) {
            return a.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i14);
        if (cCharAt == 241) {
            return a.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return a.UNCODABLE;
        }
        int i15 = i14 + 1;
        if (i15 >= length) {
            return a.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i15);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? a.ONE_DIGIT : a.TWO_DIGITS;
    }

    @Override // fq3.AbstractC27900n, yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        if (enumC85883a == EnumC85883a.CODE_128) {
            return super.mo67327a(str, enumC85883a, i14, i15, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(enumC85883a)));
    }

    @Override // fq3.AbstractC27900n
    /* renamed from: c */
    public boolean[] mo83083c(String str) throws NumberFormatException {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int iM83091b = 0;
        for (int i14 = 0; i14 < length; i14++) {
            char cCharAt = str.charAt(i14);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(cCharAt)));
                    }
                    break;
            }
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 1;
        while (true) {
            int i19 = 103;
            if (i15 >= length) {
                int[][] iArr = C27889c.f103263a;
                arrayList.add(iArr[i16 % 103]);
                arrayList.add(iArr[106]);
                int i24 = 0;
                for (int[] iArr2 : arrayList) {
                    for (int i25 : iArr2) {
                        i24 += i25;
                    }
                }
                boolean[] zArr = new boolean[i24];
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    iM83091b += AbstractC27900n.m83091b(zArr, iM83091b, (int[]) it.next(), true);
                }
                return zArr;
            }
            int iM83084f = m83084f(str, i15, i17);
            int iCharAt = 100;
            if (iM83084f == i17) {
                switch (str.charAt(i15)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i17 == 101) {
                            iCharAt = 101;
                            break;
                        }
                        break;
                    default:
                        if (i17 != 100) {
                            if (i17 != 101) {
                                iCharAt = Integer.parseInt(str.substring(i15, i15 + 2));
                                i15++;
                                break;
                            } else {
                                char cCharAt2 = str.charAt(i15);
                                iCharAt = cCharAt2 - ' ';
                                if (iCharAt < 0) {
                                    iCharAt = cCharAt2 + '@';
                                    break;
                                }
                            }
                        } else {
                            iCharAt = str.charAt(i15) - ' ';
                            break;
                        }
                        break;
                }
                i15++;
            } else {
                if (i17 != 0) {
                    i19 = iM83084f;
                } else if (iM83084f == 100) {
                    i19 = 104;
                } else if (iM83084f != 101) {
                    i19 = 105;
                }
                iCharAt = i19;
                i17 = iM83084f;
            }
            arrayList.add(C27889c.f103263a[iCharAt]);
            i16 += iCharAt * i18;
            if (i15 != 0) {
                i18++;
            }
        }
    }
}
