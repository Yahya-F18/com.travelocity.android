package s72;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db3.C21570a;
import db3.C21571b;
import db3.C21576g;
import db3.C21577h;
import db3.C21578i;
import db3.C21579j;
import db3.C21580k;
import db3.C21581l;
import db3.C21582m;
import db3.C21583n;
import db3.C21584o;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.el0;
import md0.v44;
import md0.wn3;
import md0.wq0;
import oe3.C57403a;
import oe3.C57404b;
import oe3.C57406d;
import oe3.C57407e;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68177b;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77611e;
import vb3.EnumC77614h;
import vb3.EnumC77615i;

/* compiled from: ThemeExtensions.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u0006*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0011\u001a\u00020\u0003*\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017*\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0013*\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010!\u001a\u00020\u0013*\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010$\u001a\u00020#*\u0004\u0018\u00010\u0010¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010&\u001a\u00020\u0001*\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010(\u001a\u00020\n*\u0004\u0018\u00010\u0010¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lmd0/wn3;", "Lvb3/b;", "size", "Lvb3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/wn3;Lvb3/b;)Lvb3/d;", "Lvb3/i;", "fallback", "o", "(Lmd0/wn3;Lvb3/i;)Lvb3/i;", "Lvb3/e;", "k", "(Lmd0/wn3;Lvb3/e;)Lvb3/e;", "Lvb3/h;", "m", "(Lmd0/wn3;Lvb3/h;)Lvb3/h;", "", "b", "(Ljava/lang/String;Lvb3/b;)Lvb3/d;", "Lsb3/b;", "g", "(Ljava/lang/String;)Lsb3/b;", "Lmd0/v44;", "Lkotlin/Pair;", "Ldb3/c;", "i", "(Lmd0/v44;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "Lmd0/wq0;", "h", "(Lmd0/wq0;Landroidx/compose/runtime/a;I)Ldb3/c;", PhoneLaunchActivity.TAG, "(Lmd0/v44;)Lsb3/b;", "Lmd0/el0;", "e", "(Lmd0/el0;)Lsb3/b;", "Lmd3/c;", "q", "(Ljava/lang/String;)Lmd3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lvb3/b;)Lvb3/b;", "j", "(Ljava/lang/String;)Lvb3/e;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s72.o */
/* loaded from: classes19.dex */
public final class C68039o {

    /* compiled from: ThemeExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s72.o$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272077a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f272078b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f272079c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f272080d;

        static {
            int[] iArr = new int[wn3.values().length];
            try {
                iArr[wn3.f205540g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wn3.f205541h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wn3.f205542i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wn3.f205543j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[wn3.f205544k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[wn3.f205545l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[wn3.f205548o.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[wn3.f205557x.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[wn3.f205554u.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[wn3.f205558y.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[wn3.f205555v.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[wn3.f205556w.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[wn3.f205553t.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[wn3.f205551r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[wn3.f205552s.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[wn3.f205533J.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[wn3.f205534K.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            f272077a = iArr;
            int[] iArr2 = new int[v44.values().length];
            try {
                iArr2[v44.f204555g.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[v44.f204556h.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[v44.f204558j.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[v44.f204557i.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[v44.f204559k.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            f272078b = iArr2;
            int[] iArr3 = new int[wq0.values().length];
            try {
                iArr3[wq0.f205593h.ordinal()] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[wq0.f205594i.ordinal()] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[wq0.f205605t.ordinal()] = 3;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[wq0.f205596k.ordinal()] = 4;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[wq0.f205598m.ordinal()] = 5;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[wq0.f205602q.ordinal()] = 6;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[wq0.f205600o.ordinal()] = 7;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[wq0.f205597l.ordinal()] = 8;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[wq0.f205599n.ordinal()] = 9;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr3[wq0.f205603r.ordinal()] = 10;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr3[wq0.f205601p.ordinal()] = 11;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr3[wq0.f205607v.ordinal()] = 12;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr3[wq0.f205608w.ordinal()] = 13;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr3[wq0.f205595j.ordinal()] = 14;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr3[wq0.f205592g.ordinal()] = 15;
            } catch (NoSuchFieldError unused37) {
            }
            f272079c = iArr3;
            int[] iArr4 = new int[el0.values().length];
            try {
                iArr4[el0.f190490m.ordinal()] = 1;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr4[el0.f190484g.ordinal()] = 2;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr4[el0.f190485h.ordinal()] = 3;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr4[el0.f190486i.ordinal()] = 4;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr4[el0.f190487j.ordinal()] = 5;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr4[el0.f190488k.ordinal()] = 6;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr4[el0.f190489l.ordinal()] = 7;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr4[el0.f190491n.ordinal()] = 8;
            } catch (NoSuchFieldError unused45) {
            }
            f272080d = iArr4;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC77608b m213521a(String str, @NotNull EnumC77608b fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        return Intrinsics.m123810e(str, "large") ? EnumC77608b.f316457k : Intrinsics.m123810e(str, "small") ? EnumC77608b.f316456j : fallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r3.equals("global-lowtier") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        if (r3.equals("deal-bundled") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b0, code lost:
    
        if (r3.equals("loyalty-low-tier") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bd, code lost:
    
        return new vb3.AbstractC77610d.Loyalty(vb3.EnumC77611e.f316516i, vb3.EnumC77608b.f316457k);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d8, code lost:
    
        if (r3.equals(com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys.tripParam) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e7, code lost:
    
        return new vb3.AbstractC77610d.Program(m213534n(md0.wn3.f205543j, null, 1, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ee, code lost:
    
        if (r3.equals("info") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f8, code lost:
    
        if (r3.equals("INFO") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0103, code lost:
    
        return new vb3.AbstractC77610d.Standard(vb3.EnumC77615i.f316546g, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r3.equals("STANDARD") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x015b, code lost:
    
        if (r3.equals("sponsored") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0165, code lost:
    
        return new vb3.AbstractC77610d.Standard(vb3.EnumC77615i.f316544e, r4);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @org.jetbrains.annotations.NotNull
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final vb3.AbstractC77610d m213522b(java.lang.String r3, @org.jetbrains.annotations.NotNull vb3.EnumC77608b r4) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.C68039o.m213522b(java.lang.String, vb3.b):vb3.d");
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC77610d m213523c(wn3 wn3Var, @NotNull EnumC77608b size) {
        Intrinsics.checkNotNullParameter(size, "size");
        switch (wn3Var == null ? -1 : a.f272077a[wn3Var.ordinal()]) {
            case 1:
                return new AbstractC77610d.Standard(EnumC77615i.f316548i, size);
            case 2:
                return new AbstractC77610d.Program(EnumC77614h.f316536e);
            case 3:
                return new AbstractC77610d.Program(EnumC77614h.f316536e);
            case 4:
                return new AbstractC77610d.Program(EnumC77614h.f316538g);
            case 5:
                return new AbstractC77610d.Program(EnumC77614h.f316536e);
            case 6:
                return new AbstractC77610d.Program(EnumC77614h.f316537f);
            case 7:
                return new AbstractC77610d.Standard(EnumC77615i.f316546g, size);
            case 8:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316516i, size);
            case 9:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316520m, size);
            case 10:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316515h, size);
            case 11:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316519l, size);
            case 12:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316514g, size);
            case 13:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316518k, size);
            case 14:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316513f, size);
            case 15:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316517j, size);
            case 16:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316521n, size);
            case 17:
                return new AbstractC77610d.Loyalty(EnumC77611e.f316521n, size);
            default:
                return new AbstractC77610d.Standard(EnumC77615i.f316544e, size);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC77610d m213524d(String str, EnumC77608b enumC77608b, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC77608b = EnumC77608b.f316456j;
        }
        return m213522b(str, enumC77608b);
    }

    @NotNull
    /* renamed from: e */
    public static final EnumC68177b m213525e(el0 el0Var) {
        switch (el0Var == null ? -1 : a.f272080d[el0Var.ordinal()]) {
            case 1:
                return EnumC68177b.f272713e;
            case 2:
                return EnumC68177b.f272721m;
            case 3:
                return EnumC68177b.f272720l;
            case 4:
                return EnumC68177b.f272718j;
            case 5:
                return EnumC68177b.f272719k;
            case 6:
                return EnumC68177b.f272717i;
            case 7:
                return EnumC68177b.f272722n;
            case 8:
                return EnumC68177b.f272714f;
            default:
                return EnumC68177b.f272713e;
        }
    }

    @NotNull
    /* renamed from: f */
    public static final EnumC68177b m213526f(v44 v44Var) {
        return (v44Var == null ? -1 : a.f272078b[v44Var.ordinal()]) == 5 ? EnumC68177b.f272722n : EnumC68177b.f272713e;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: g */
    public static final EnumC68177b m213527g(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1840207538:
                    if (str.equals("global-loyalty-standard")) {
                        return EnumC68177b.f272717i;
                    }
                    break;
                case -1222074480:
                    if (str.equals("global-loyalty-extra-high")) {
                        return EnumC68177b.f272721m;
                    }
                    break;
                case -817598092:
                    if (str.equals("secondary")) {
                        return EnumC68177b.f272714f;
                    }
                    break;
                case -681210700:
                    if (str.equals("highlight")) {
                        return EnumC68177b.f272722n;
                    }
                    break;
                case -505555866:
                    if (str.equals("global-loyalty-middle")) {
                        return EnumC68177b.f272719k;
                    }
                    break;
                case -314765822:
                    if (str.equals("primary")) {
                        return EnumC68177b.f272713e;
                    }
                    break;
                case 737411619:
                    if (str.equals("global-loyalty-low")) {
                        return EnumC68177b.f272718j;
                    }
                    break;
                case 1384798387:
                    if (str.equals("global-loyalty-high")) {
                        return EnumC68177b.f272720l;
                    }
                    break;
            }
        }
        return EnumC68177b.f272713e;
    }

    /* renamed from: h */
    public static final EGDSColorTheme m213528h(wq0 wq0Var, InterfaceC3048a interfaceC3048a, int i14) {
        EGDSColorTheme eGDSColorThemeM63343a;
        interfaceC3048a.mo12271u(-63758209);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-63758209, i14, -1, "com.eg.shareduicomponents.helper.extensions.toEGDSLoyaltyBackgroundTheme (ThemeExtensions.kt:215)");
        }
        switch (wq0Var != null ? a.f272079c[wq0Var.ordinal()] : -1) {
            case 1:
                interfaceC3048a.mo12271u(-1763255890);
                eGDSColorThemeM63343a = C21570a.m63343a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 2:
                interfaceC3048a.mo12271u(-1763253940);
                eGDSColorThemeM63343a = C21571b.m63344a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 3:
                interfaceC3048a.mo12271u(-1763252019);
                eGDSColorThemeM63343a = C21584o.m63419a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 4:
                interfaceC3048a.mo12271u(-1763249475);
                eGDSColorThemeM63343a = C21577h.m63412a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 5:
                interfaceC3048a.mo12271u(-1763246632);
                eGDSColorThemeM63343a = C21579j.m63414a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 6:
                interfaceC3048a.mo12271u(-1763243977);
                eGDSColorThemeM63343a = C21583n.m63418a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 7:
                interfaceC3048a.mo12271u(-1763241353);
                eGDSColorThemeM63343a = C21581l.m63416a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 8:
                interfaceC3048a.mo12271u(-1763238269);
                eGDSColorThemeM63343a = C21576g.m63411a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 9:
                interfaceC3048a.mo12271u(-1763235010);
                eGDSColorThemeM63343a = C21578i.m63413a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 10:
                interfaceC3048a.mo12271u(-1763231939);
                eGDSColorThemeM63343a = C21582m.m63417a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 11:
                interfaceC3048a.mo12271u(-1763228899);
                eGDSColorThemeM63343a = C21580k.m63415a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 12:
                interfaceC3048a.mo12271u(-1763226319);
                eGDSColorThemeM63343a = C57406d.m179286a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 13:
                interfaceC3048a.mo12271u(-1763224111);
                eGDSColorThemeM63343a = C57407e.m179287a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 14:
                interfaceC3048a.mo12271u(-1763222068);
                eGDSColorThemeM63343a = C57404b.m179284a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 15:
                interfaceC3048a.mo12271u(-1763220305);
                eGDSColorThemeM63343a = C57403a.m179283a(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            default:
                interfaceC3048a.mo12271u(1174781602);
                interfaceC3048a.mo12262r();
                eGDSColorThemeM63343a = null;
                break;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorThemeM63343a;
    }

    @NotNull
    /* renamed from: i */
    public static final Pair<EGDSColorTheme, EGDSColorTheme> m213529i(v44 v44Var, InterfaceC3048a interfaceC3048a, int i14) {
        Pair<EGDSColorTheme, EGDSColorTheme> pair;
        interfaceC3048a.mo12271u(-849984301);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-849984301, i14, -1, "com.eg.shareduicomponents.helper.extensions.toEGDSLoyaltyBackgroundTheme (ThemeExtensions.kt:186)");
        }
        int i15 = v44Var != null ? a.f272078b[v44Var.ordinal()] : -1;
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-1763282237);
            pair = new Pair<>(C21577h.m63412a(interfaceC3048a, 0), C21576g.m63411a(interfaceC3048a, 0));
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-1763277127);
            pair = new Pair<>(C21579j.m63414a(interfaceC3048a, 0), C21578i.m63413a(interfaceC3048a, 0));
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(-1763272361);
            pair = new Pair<>(C21583n.m63418a(interfaceC3048a, 0), C21582m.m63417a(interfaceC3048a, 0));
            interfaceC3048a.mo12262r();
        } else if (i15 != 4) {
            interfaceC3048a.mo12271u(-1763264292);
            pair = new Pair<>(C21584o.m63419a(interfaceC3048a, 0), C21571b.m63344a(interfaceC3048a, 0));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1763267657);
            pair = new Pair<>(C21581l.m63416a(interfaceC3048a, 0), C21580k.m63415a(interfaceC3048a, 0));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: j */
    public static final EnumC77611e m213530j(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1753782501:
                    if (str.equals("deal-member")) {
                        return EnumC77611e.f316512e;
                    }
                    break;
                case -1684304252:
                    if (str.equals("hightier")) {
                        return EnumC77611e.f316514g;
                    }
                    break;
                case -1526518431:
                    if (str.equals("global-middletier")) {
                        return EnumC77611e.f316519l;
                    }
                    break;
                case -1093266796:
                    if (str.equals("extrahightier")) {
                        return EnumC77611e.f316513f;
                    }
                    break;
                case -437326358:
                    if (str.equals("global-extrahightier")) {
                        return EnumC77611e.f316517j;
                    }
                    break;
                case -219122322:
                    if (str.equals("global-hightier")) {
                        return EnumC77611e.f316518k;
                    }
                    break;
                case 116765:
                    if (str.equals("vip")) {
                        return EnumC77611e.f316521n;
                    }
                    break;
                case 1055626282:
                    if (str.equals("midtier")) {
                        return EnumC77611e.f316515h;
                    }
                    break;
            }
        }
        return EnumC77611e.f316520m;
    }

    @NotNull
    /* renamed from: k */
    public static final EnumC77611e m213531k(wn3 wn3Var, @NotNull EnumC77611e fallback) {
        EnumC77611e enumC77611e;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (wn3Var != null) {
            EnumC77611e[] enumC77611eArrValues = EnumC77611e.values();
            int length = enumC77611eArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC77611e = null;
                    break;
                }
                enumC77611e = enumC77611eArrValues[i14];
                if (Intrinsics.m123810e(wn3Var.getRawValue(), enumC77611e.getTheme().name())) {
                    break;
                }
                i14++;
            }
            if (enumC77611e != null) {
                return enumC77611e;
            }
        }
        return fallback;
    }

    /* renamed from: l */
    public static /* synthetic */ EnumC77611e m213532l(wn3 wn3Var, EnumC77611e enumC77611e, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC77611e = EnumC77611e.f316521n;
        }
        return m213531k(wn3Var, enumC77611e);
    }

    @NotNull
    /* renamed from: m */
    public static final EnumC77614h m213533m(wn3 wn3Var, @NotNull EnumC77614h fallback) {
        EnumC77614h enumC77614h;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (wn3Var != null) {
            EnumC77614h[] enumC77614hArrValues = EnumC77614h.values();
            int length = enumC77614hArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC77614h = null;
                    break;
                }
                enumC77614h = enumC77614hArrValues[i14];
                if (Intrinsics.m123810e(wn3Var.getRawValue(), enumC77614h.getTheme().name())) {
                    break;
                }
                i14++;
            }
            if (enumC77614h != null) {
                return enumC77614h;
            }
        }
        return fallback;
    }

    /* renamed from: n */
    public static /* synthetic */ EnumC77614h m213534n(wn3 wn3Var, EnumC77614h enumC77614h, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC77614h = EnumC77614h.f316536e;
        }
        return m213533m(wn3Var, enumC77614h);
    }

    @NotNull
    /* renamed from: o */
    public static final EnumC77615i m213535o(wn3 wn3Var, @NotNull EnumC77615i fallback) {
        EnumC77615i enumC77615i;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (wn3Var != null) {
            EnumC77615i[] enumC77615iArrValues = EnumC77615i.values();
            int length = enumC77615iArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC77615i = null;
                    break;
                }
                enumC77615i = enumC77615iArrValues[i14];
                if (Intrinsics.m123810e(wn3Var.getRawValue(), enumC77615i.getTheme().name())) {
                    break;
                }
                i14++;
            }
            if (enumC77615i != null) {
                return enumC77615i;
            }
        }
        return fallback;
    }

    /* renamed from: p */
    public static /* synthetic */ EnumC77615i m213536p(wn3 wn3Var, EnumC77615i enumC77615i, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC77615i = EnumC77615i.f316544e;
        }
        return m213535o(wn3Var, enumC77615i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r1.equals("global-loyalty-low") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r1.equals("global-loyalty-middle") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r1.equals("global-loyalty-extra-high") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        if (r1.equals("global-loyalty-standard") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
    
        return md3.EnumC52075c.f208141l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1.equals("global-loyalty-high") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @org.jetbrains.annotations.NotNull
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final md3.EnumC52075c m213537q(java.lang.String r1) {
        /*
            if (r1 == 0) goto L39
            int r0 = r1.hashCode()
            switch(r0) {
                case -1840207538: goto L2e;
                case -1222074480: goto L25;
                case -505555866: goto L1c;
                case 737411619: goto L13;
                case 1384798387: goto La;
                default: goto L9;
            }
        L9:
            goto L39
        La:
            java.lang.String r0 = "global-loyalty-high"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L36
            goto L39
        L13:
            java.lang.String r0 = "global-loyalty-low"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L36
            goto L39
        L1c:
            java.lang.String r0 = "global-loyalty-middle"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L36
            goto L39
        L25:
            java.lang.String r0 = "global-loyalty-extra-high"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L36
            goto L39
        L2e:
            java.lang.String r0 = "global-loyalty-standard"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L39
        L36:
            md3.c r1 = md3.EnumC52075c.f208141l
            return r1
        L39:
            md3.c r1 = md3.EnumC52075c.f208134e
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.C68039o.m213537q(java.lang.String):md3.c");
    }
}
