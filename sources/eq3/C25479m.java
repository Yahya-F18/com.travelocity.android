package eq3;

/* compiled from: TextEncoder.java */
/* renamed from: eq3.m */
/* loaded from: classes11.dex */
public final class C25479m extends C25469c {
    @Override // eq3.C25469c
    /* renamed from: c */
    public int mo75508c(char c14, StringBuilder sb4) {
        if (c14 == ' ') {
            sb4.append((char) 3);
            return 1;
        }
        if (c14 >= '0' && c14 <= '9') {
            sb4.append((char) (c14 - ','));
            return 1;
        }
        if (c14 >= 'a' && c14 <= 'z') {
            sb4.append((char) (c14 - 'S'));
            return 1;
        }
        if (c14 < ' ') {
            sb4.append((char) 0);
            sb4.append(c14);
            return 2;
        }
        if (c14 >= '!' && c14 <= '/') {
            sb4.append((char) 1);
            sb4.append((char) (c14 - '!'));
            return 2;
        }
        if (c14 >= ':' && c14 <= '@') {
            sb4.append((char) 1);
            sb4.append((char) (c14 - '+'));
            return 2;
        }
        if (c14 >= '[' && c14 <= '_') {
            sb4.append((char) 1);
            sb4.append((char) (c14 - 'E'));
            return 2;
        }
        if (c14 == '`') {
            sb4.append((char) 2);
            sb4.append((char) (c14 - '`'));
            return 2;
        }
        if (c14 >= 'A' && c14 <= 'Z') {
            sb4.append((char) 2);
            sb4.append((char) (c14 - '@'));
            return 2;
        }
        if (c14 < '{' || c14 > 127) {
            sb4.append("\u0001\u001e");
            return mo75508c((char) (c14 - 128), sb4) + 2;
        }
        sb4.append((char) 2);
        sb4.append((char) (c14 - '`'));
        return 2;
    }

    @Override // eq3.C25469c
    /* renamed from: e */
    public int mo75509e() {
        return 2;
    }
}
