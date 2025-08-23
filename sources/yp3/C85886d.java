package yp3;

import bq3.C6900b;
import com.google.zxing.WriterException;
import dq3.C22979a;
import fq3.C27888b;
import fq3.C27890d;
import fq3.C27892f;
import fq3.C27894h;
import fq3.C27896j;
import fq3.C27897k;
import fq3.C27898l;
import fq3.C27901o;
import fq3.C27905s;
import gq3.C30583a;
import iq3.C35404a;
import java.util.Map;
import zp3.C88169a;

/* compiled from: MultiFormatWriter.java */
/* renamed from: yp3.d */
/* loaded from: classes11.dex */
public final class C85886d implements InterfaceC85887e {

    /* compiled from: MultiFormatWriter.java */
    /* renamed from: yp3.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f354197a;

        static {
            int[] iArr = new int[EnumC85883a.values().length];
            f354197a = iArr;
            try {
                iArr[EnumC85883a.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f354197a[EnumC85883a.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f354197a[EnumC85883a.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f354197a[EnumC85883a.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f354197a[EnumC85883a.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f354197a[EnumC85883a.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f354197a[EnumC85883a.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f354197a[EnumC85883a.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f354197a[EnumC85883a.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f354197a[EnumC85883a.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f354197a[EnumC85883a.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f354197a[EnumC85883a.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f354197a[EnumC85883a.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        InterfaceC85887e c27897k;
        switch (a.f354197a[enumC85883a.ordinal()]) {
            case 1:
                c27897k = new C27897k();
                break;
            case 2:
                c27897k = new C27905s();
                break;
            case 3:
                c27897k = new C27896j();
                break;
            case 4:
                c27897k = new C27901o();
                break;
            case 5:
                c27897k = new C35404a();
                break;
            case 6:
                c27897k = new C27892f();
                break;
            case 7:
                c27897k = new C27894h();
                break;
            case 8:
                c27897k = new C27890d();
                break;
            case 9:
                c27897k = new C27898l();
                break;
            case 10:
                c27897k = new C30583a();
                break;
            case 11:
                c27897k = new C27888b();
                break;
            case 12:
                c27897k = new C22979a();
                break;
            case 13:
                c27897k = new C88169a();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(enumC85883a)));
        }
        return c27897k.mo67327a(str, enumC85883a, i14, i15, map);
    }
}
