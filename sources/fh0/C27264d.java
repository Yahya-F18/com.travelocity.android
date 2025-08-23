package fh0;

import bf0.InterfaceC6448a;
import bh0.EnumC6538k;
import cf0.EnumC8118c;
import cf0.NetworkInfo;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eh0.ResourceTiming;
import fh0.C27269i;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import vh0.ActionEvent;
import vh0.ErrorEvent;
import vh0.LongTaskEvent;
import vh0.ResourceEvent;
import vh0.ViewEvent;
import zg0.EnumC87224c;
import zg0.EnumC87226e;
import zg0.EnumC87230i;
import zg0.EnumC87231j;

/* compiled from: RumEventExt.kt */
@Metadata(m122959d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u0019H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0015\u0010!\u001a\u0004\u0018\u00010 *\u00020\u0019H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0015\u0010$\u001a\u0004\u0018\u00010#*\u00020\u0019H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0015\u0010'\u001a\u0004\u0018\u00010&*\u00020\u0019H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010+\u001a\u00020**\u00020)H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010/\u001a\u00020.*\u00020-H\u0000¢\u0006\u0004\b/\u00100\u001a\u0013\u00102\u001a\u000201*\u00020-H\u0000¢\u0006\u0004\b2\u00103\u001a\u0013\u00105\u001a\u000204*\u00020-H\u0000¢\u0006\u0004\b5\u00106\u001a\u0013\u00108\u001a\u000207*\u00020-H\u0000¢\u0006\u0004\b8\u00109\u001a\u0013\u0010;\u001a\u00020:*\u00020-H\u0000¢\u0006\u0004\b;\u0010<\u001a\u0013\u0010>\u001a\u00020=*\u00020-H\u0000¢\u0006\u0004\b>\u0010?\u001a\u0013\u0010B\u001a\u00020A*\u00020@H\u0000¢\u0006\u0004\bB\u0010C\u001a\u0013\u0010E\u001a\u00020D*\u00020@H\u0000¢\u0006\u0004\bE\u0010F\u001a\u0013\u0010H\u001a\u00020G*\u00020@H\u0000¢\u0006\u0004\bH\u0010I\u001a\u0013\u0010K\u001a\u00020J*\u00020@H\u0000¢\u0006\u0004\bK\u0010L\u001a\u0013\u0010N\u001a\u00020M*\u00020@H\u0000¢\u0006\u0004\bN\u0010O\u001a%\u0010S\u001a\u0004\u0018\u00010R*\u00020P2\u0006\u0010Q\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\bS\u0010T\u001a%\u0010W\u001a\u0004\u0018\u00010V*\u00020U2\u0006\u0010Q\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\bW\u0010X\u001a%\u0010[\u001a\u0004\u0018\u00010Z*\u00020Y2\u0006\u0010Q\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b[\u0010\\\u001a%\u0010_\u001a\u0004\u0018\u00010^*\u00020]2\u0006\u0010Q\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b_\u0010`\u001a%\u0010c\u001a\u0004\u0018\u00010b*\u00020a2\u0006\u0010Q\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\bc\u0010d\u001a\u0013\u0010g\u001a\u00020f*\u00020eH\u0000¢\u0006\u0004\bg\u0010h\u001a\u0013\u0010j\u001a\u00020i*\u00020eH\u0000¢\u0006\u0004\bj\u0010k\u001a\u0013\u0010m\u001a\u00020l*\u00020eH\u0000¢\u0006\u0004\bm\u0010n\u001a\u0013\u0010p\u001a\u00020o*\u00020eH\u0000¢\u0006\u0004\bp\u0010q\u001a\u0013\u0010s\u001a\u00020r*\u00020eH\u0000¢\u0006\u0004\bs\u0010t¨\u0006u"}, m122960d2 = {"Lzg0/j;", "Lvh0/d$y;", "s", "(Lzg0/j;)Lvh0/d$y;", "Lvh0/b$g0;", "k", "(Lzg0/j;)Lvh0/b$g0;", "", "Lbf0/a;", "internalLogger", "Lvh0/d$z;", "q", "(Ljava/lang/String;Lbf0/a;)Lvh0/d$z;", "Lzg0/i;", "Lvh0/d$l0;", "y", "(Lzg0/i;)Lvh0/d$l0;", "Lzg0/e;", "Lvh0/b$b0;", Defaults.ABLY_VERSION_PARAM, "(Lzg0/e;)Lvh0/b$b0;", "Lbh0/k;", "Lvh0/b$n0;", "w", "(Lbh0/k;)Lvh0/b$n0;", "Leh0/a;", "Lvh0/d$s;", "b", "(Leh0/a;)Lvh0/d$s;", "Lvh0/d$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Leh0/a;)Lvh0/d$h;", "Lvh0/d$n0;", PhoneLaunchActivity.TAG, "(Leh0/a;)Lvh0/d$n0;", "Lvh0/d$v;", "d", "(Leh0/a;)Lvh0/d$v;", "Lvh0/d$t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Leh0/a;)Lvh0/d$t;", "Lzg0/c;", "Lvh0/a$d;", "x", "(Lzg0/c;)Lvh0/a$d;", "Lcf0/d;", "Lvh0/d$i;", "r", "(Lcf0/d;)Lvh0/d$i;", "Lvh0/b$k;", "j", "(Lcf0/d;)Lvh0/b$k;", "Lvh0/c$h;", "n", "(Lcf0/d;)Lvh0/c$h;", "Lvh0/e$h;", "z", "(Lcf0/d;)Lvh0/e$h;", "Lvh0/a$n;", "g", "(Lcf0/d;)Lvh0/a$n;", "", "e", "(Lcf0/d;)Z", "Lcf0/c;", "Lvh0/e$r;", "A", "(Lcf0/c;)Lvh0/e$r;", "Lvh0/a$x;", "h", "(Lcf0/c;)Lvh0/a$x;", "Lvh0/c$o;", "o", "(Lcf0/c;)Lvh0/c$o;", "Lvh0/d$q;", "t", "(Lcf0/c;)Lvh0/d$q;", "Lvh0/b$s;", "l", "(Lcf0/c;)Lvh0/b$s;", "Lvh0/e$a1$a;", "source", "Lvh0/e$a1;", "G", "(Lvh0/e$a1$a;Ljava/lang/String;Lbf0/a;)Lvh0/e$a1;", "Lvh0/c$x$a;", "Lvh0/c$x;", "E", "(Lvh0/c$x$a;Ljava/lang/String;Lbf0/a;)Lvh0/c$x;", "Lvh0/b$z$a;", "Lvh0/b$z;", "D", "(Lvh0/b$z$a;Ljava/lang/String;Lbf0/a;)Lvh0/b$z;", "Lvh0/a$g$a;", "Lvh0/a$g;", "C", "(Lvh0/a$g$a;Ljava/lang/String;Lbf0/a;)Lvh0/a$g;", "Lvh0/d$j0$a;", "Lvh0/d$j0;", "F", "(Lvh0/d$j0$a;Ljava/lang/String;Lbf0/a;)Lvh0/d$j0;", "Lfh0/i$c;", "Lvh0/e$s0;", "B", "(Lfh0/i$c;)Lvh0/e$s0;", "Lvh0/a$j0;", "i", "(Lfh0/i$c;)Lvh0/a$j0;", "Lvh0/b$m0;", "m", "(Lfh0/i$c;)Lvh0/b$m0;", "Lvh0/d$m0;", "u", "(Lfh0/i$c;)Lvh0/d$m0;", "Lvh0/c$c0;", "p", "(Lfh0/i$c;)Lvh0/c$c0;", "dd-sdk-android-rum_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fh0.d */
/* loaded from: classes17.dex */
public final class C27264d {

    /* compiled from: RumEventExt.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f99859a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f99860b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f99861c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f99862d;

        /* renamed from: e */
        public static final /* synthetic */ int[] f99863e;

        /* renamed from: f */
        public static final /* synthetic */ int[] f99864f;

        /* renamed from: g */
        public static final /* synthetic */ int[] f99865g;

        /* renamed from: h */
        public static final /* synthetic */ int[] f99866h;

        static {
            int[] iArr = new int[EnumC87231j.values().length];
            try {
                iArr[EnumC87231j.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC87231j.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC87231j.HEAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC87231j.PUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC87231j.DELETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC87231j.PATCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC87231j.TRACE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC87231j.OPTIONS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC87231j.CONNECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f99859a = iArr;
            int[] iArr2 = new int[EnumC87230i.values().length];
            try {
                iArr2[EnumC87230i.BEACON.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC87230i.FETCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC87230i.XHR.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC87230i.DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[EnumC87230i.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[EnumC87230i.JS.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[EnumC87230i.FONT.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[EnumC87230i.CSS.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[EnumC87230i.MEDIA.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[EnumC87230i.NATIVE.ordinal()] = 10;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[EnumC87230i.UNKNOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[EnumC87230i.OTHER.ordinal()] = 12;
            } catch (NoSuchFieldError unused21) {
            }
            f99860b = iArr2;
            int[] iArr3 = new int[EnumC87226e.values().length];
            try {
                iArr3[EnumC87226e.NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[EnumC87226e.SOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[EnumC87226e.CONSOLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[EnumC87226e.LOGGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[EnumC87226e.AGENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[EnumC87226e.WEBVIEW.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[EnumC87226e.CUSTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[EnumC87226e.REPORT.ordinal()] = 8;
            } catch (NoSuchFieldError unused29) {
            }
            f99861c = iArr3;
            int[] iArr4 = new int[EnumC6538k.values().length];
            try {
                iArr4[EnumC6538k.ANDROID.ordinal()] = 1;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr4[EnumC6538k.BROWSER.ordinal()] = 2;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr4[EnumC6538k.REACT_NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr4[EnumC6538k.FLUTTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr4[EnumC6538k.NDK.ordinal()] = 5;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr4[EnumC6538k.NDK_IL2CPP.ordinal()] = 6;
            } catch (NoSuchFieldError unused35) {
            }
            f99862d = iArr4;
            int[] iArr5 = new int[EnumC87224c.values().length];
            try {
                iArr5[EnumC87224c.TAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr5[EnumC87224c.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr5[EnumC87224c.SWIPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr5[EnumC87224c.CLICK.ordinal()] = 4;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr5[EnumC87224c.BACK.ordinal()] = 5;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr5[EnumC87224c.CUSTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused41) {
            }
            f99863e = iArr5;
            int[] iArr6 = new int[NetworkInfo.b.values().length];
            try {
                iArr6[NetworkInfo.b.NETWORK_ETHERNET.ordinal()] = 1;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_WIMAX.ordinal()] = 3;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_BLUETOOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_2G.ordinal()] = 5;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_3G.ordinal()] = 6;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_4G.ordinal()] = 7;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_5G.ordinal()] = 8;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_MOBILE_OTHER.ordinal()] = 9;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_CELLULAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_OTHER.ordinal()] = 11;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr6[NetworkInfo.b.NETWORK_NOT_CONNECTED.ordinal()] = 12;
            } catch (NoSuchFieldError unused53) {
            }
            f99864f = iArr6;
            int[] iArr7 = new int[EnumC8118c.values().length];
            try {
                iArr7[EnumC8118c.MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr7[EnumC8118c.TABLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr7[EnumC8118c.TV.ordinal()] = 3;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr7[EnumC8118c.DESKTOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr7[EnumC8118c.GAMING_CONSOLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr7[EnumC8118c.BOT.ordinal()] = 6;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr7[EnumC8118c.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused60) {
            }
            f99865g = iArr7;
            int[] iArr8 = new int[C27269i.c.values().length];
            try {
                iArr8[C27269i.c.USER_APP_LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr8[C27269i.c.INACTIVITY_TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr8[C27269i.c.MAX_DURATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr8[C27269i.c.EXPLICIT_STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr8[C27269i.c.BACKGROUND_LAUNCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr8[C27269i.c.PREWARM.ordinal()] = 6;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr8[C27269i.c.FROM_NON_INTERACTIVE_SESSION.ordinal()] = 7;
            } catch (NoSuchFieldError unused67) {
            }
            f99866h = iArr8;
        }
    }

    /* compiled from: RumEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.d$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f99867d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f99867d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to convert [" + this.f99867d + "] to a valid graphql operation type";
        }
    }

    /* compiled from: RumEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.d$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f99868d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f99868d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You are using an unknown source %s for your events", Arrays.copyOf(new Object[]{this.f99868d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.d$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f99869d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f99869d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You are using an unknown source %s for your events", Arrays.copyOf(new Object[]{this.f99869d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.d$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f99870d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f99870d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You are using an unknown source %s for your events", Arrays.copyOf(new Object[]{this.f99870d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.d$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f99871d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f99871d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You are using an unknown source %s for your events", Arrays.copyOf(new Object[]{this.f99871d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.d$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f99872d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.f99872d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You are using an unknown source %s for your events", Arrays.copyOf(new Object[]{this.f99872d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    @NotNull
    /* renamed from: A */
    public static final ViewEvent.r m80831A(@NotNull EnumC8118c enumC8118c) {
        Intrinsics.checkNotNullParameter(enumC8118c, "<this>");
        switch (a.f99865g[enumC8118c.ordinal()]) {
            case 1:
                return ViewEvent.r.MOBILE;
            case 2:
                return ViewEvent.r.TABLET;
            case 3:
                return ViewEvent.r.TV;
            case 4:
                return ViewEvent.r.DESKTOP;
            case 5:
                return ViewEvent.r.GAMING_CONSOLE;
            case 6:
                return ViewEvent.r.BOT;
            case 7:
                return ViewEvent.r.OTHER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: B */
    public static final ViewEvent.s0 m80832B(@NotNull C27269i.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        switch (a.f99866h[cVar.ordinal()]) {
            case 1:
                return ViewEvent.s0.USER_APP_LAUNCH;
            case 2:
                return ViewEvent.s0.INACTIVITY_TIMEOUT;
            case 3:
                return ViewEvent.s0.MAX_DURATION;
            case 4:
                return ViewEvent.s0.EXPLICIT_STOP;
            case 5:
                return ViewEvent.s0.BACKGROUND_LAUNCH;
            case 6:
                return ViewEvent.s0.PREWARM;
            case 7:
                return ViewEvent.s0.FROM_NON_INTERACTIVE_SESSION;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: C */
    public static final ActionEvent.g m80833C(@NotNull ActionEvent.g.Companion companion, @NotNull String source, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            return companion.m243970a(source);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new f(source), e14, false, null, 48, null);
            return null;
        }
    }

    /* renamed from: D */
    public static final ErrorEvent.z m80834D(@NotNull ErrorEvent.z.Companion companion, @NotNull String source, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            return companion.m244179a(source);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new e(source), e14, false, null, 48, null);
            return null;
        }
    }

    /* renamed from: E */
    public static final LongTaskEvent.x m80835E(@NotNull LongTaskEvent.x.Companion companion, @NotNull String source, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            return companion.m244274a(source);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new d(source), e14, false, null, 48, null);
            return null;
        }
    }

    /* renamed from: F */
    public static final ResourceEvent.j0 m80836F(@NotNull ResourceEvent.j0.Companion companion, @NotNull String source, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            return companion.m244334a(source);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new g(source), e14, false, null, 48, null);
            return null;
        }
    }

    /* renamed from: G */
    public static final ViewEvent.a1 m80837G(@NotNull ViewEvent.a1.Companion companion, @NotNull String source, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            return companion.m244433a(source);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new c(source), e14, false, null, 48, null);
            return null;
        }
    }

    /* renamed from: a */
    public static final ResourceEvent.Connect m80838a(@NotNull ResourceTiming resourceTiming) {
        Intrinsics.checkNotNullParameter(resourceTiming, "<this>");
        if (resourceTiming.getConnectStart() > 0) {
            return new ResourceEvent.Connect(resourceTiming.getConnectDuration(), resourceTiming.getConnectStart());
        }
        return null;
    }

    /* renamed from: b */
    public static final ResourceEvent.Dns m80839b(@NotNull ResourceTiming resourceTiming) {
        Intrinsics.checkNotNullParameter(resourceTiming, "<this>");
        if (resourceTiming.getDnsStart() > 0) {
            return new ResourceEvent.Dns(resourceTiming.getDnsDuration(), resourceTiming.getDnsStart());
        }
        return null;
    }

    /* renamed from: c */
    public static final ResourceEvent.Download m80840c(@NotNull ResourceTiming resourceTiming) {
        Intrinsics.checkNotNullParameter(resourceTiming, "<this>");
        if (resourceTiming.getDownloadStart() > 0) {
            return new ResourceEvent.Download(resourceTiming.getDownloadDuration(), resourceTiming.getDownloadStart());
        }
        return null;
    }

    /* renamed from: d */
    public static final ResourceEvent.FirstByte m80841d(@NotNull ResourceTiming resourceTiming) {
        Intrinsics.checkNotNullParameter(resourceTiming, "<this>");
        if (resourceTiming.getFirstByteStart() < 0 || resourceTiming.getFirstByteDuration() <= 0) {
            return null;
        }
        return new ResourceEvent.FirstByte(resourceTiming.getFirstByteDuration(), resourceTiming.getFirstByteStart());
    }

    /* renamed from: e */
    public static final boolean m80842e(@NotNull NetworkInfo networkInfo) {
        Intrinsics.checkNotNullParameter(networkInfo, "<this>");
        return networkInfo.getConnectivity() != NetworkInfo.b.NETWORK_NOT_CONNECTED;
    }

    /* renamed from: f */
    public static final ResourceEvent.Ssl m80843f(@NotNull ResourceTiming resourceTiming) {
        Intrinsics.checkNotNullParameter(resourceTiming, "<this>");
        if (resourceTiming.getSslStart() > 0) {
            return new ResourceEvent.Ssl(resourceTiming.getSslDuration(), resourceTiming.getSslStart());
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public static final ActionEvent.Connectivity m80844g(@NotNull NetworkInfo networkInfo) {
        List listM123518e;
        Intrinsics.checkNotNullParameter(networkInfo, "<this>");
        ActionEvent.k0 k0Var = m80842e(networkInfo) ? ActionEvent.k0.CONNECTED : ActionEvent.k0.NOT_CONNECTED;
        switch (a.f99864f[networkInfo.getConnectivity().ordinal()]) {
            case 1:
                listM123518e = C41062e.m123518e(ActionEvent.c0.ETHERNET);
                break;
            case 2:
                listM123518e = C41062e.m123518e(ActionEvent.c0.WIFI);
                break;
            case 3:
                listM123518e = C41062e.m123518e(ActionEvent.c0.WIMAX);
                break;
            case 4:
                listM123518e = C41062e.m123518e(ActionEvent.c0.BLUETOOTH);
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                listM123518e = C41062e.m123518e(ActionEvent.c0.CELLULAR);
                break;
            case 11:
                listM123518e = C41062e.m123518e(ActionEvent.c0.OTHER);
                break;
            case 12:
                listM123518e = C41063f.m123527n();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new ActionEvent.Connectivity(k0Var, listM123518e, null, (networkInfo.getCellularTechnology() == null && networkInfo.getCarrierName() == null) ? null : new ActionEvent.Cellular(networkInfo.getCellularTechnology(), networkInfo.getCarrierName()), 4, null);
    }

    @NotNull
    /* renamed from: h */
    public static final ActionEvent.x m80845h(@NotNull EnumC8118c enumC8118c) {
        Intrinsics.checkNotNullParameter(enumC8118c, "<this>");
        switch (a.f99865g[enumC8118c.ordinal()]) {
            case 1:
                return ActionEvent.x.MOBILE;
            case 2:
                return ActionEvent.x.TABLET;
            case 3:
                return ActionEvent.x.TV;
            case 4:
                return ActionEvent.x.DESKTOP;
            case 5:
                return ActionEvent.x.GAMING_CONSOLE;
            case 6:
                return ActionEvent.x.BOT;
            case 7:
                return ActionEvent.x.OTHER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: i */
    public static final ActionEvent.j0 m80846i(@NotNull C27269i.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        switch (a.f99866h[cVar.ordinal()]) {
            case 1:
                return ActionEvent.j0.USER_APP_LAUNCH;
            case 2:
                return ActionEvent.j0.INACTIVITY_TIMEOUT;
            case 3:
                return ActionEvent.j0.MAX_DURATION;
            case 4:
                return ActionEvent.j0.EXPLICIT_STOP;
            case 5:
                return ActionEvent.j0.BACKGROUND_LAUNCH;
            case 6:
                return ActionEvent.j0.PREWARM;
            case 7:
                return ActionEvent.j0.FROM_NON_INTERACTIVE_SESSION;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: j */
    public static final ErrorEvent.Connectivity m80847j(@NotNull NetworkInfo networkInfo) {
        List listM123518e;
        Intrinsics.checkNotNullParameter(networkInfo, "<this>");
        ErrorEvent.o0 o0Var = m80842e(networkInfo) ? ErrorEvent.o0.CONNECTED : ErrorEvent.o0.NOT_CONNECTED;
        switch (a.f99864f[networkInfo.getConnectivity().ordinal()]) {
            case 1:
                listM123518e = C41062e.m123518e(ErrorEvent.e0.ETHERNET);
                break;
            case 2:
                listM123518e = C41062e.m123518e(ErrorEvent.e0.WIFI);
                break;
            case 3:
                listM123518e = C41062e.m123518e(ErrorEvent.e0.WIMAX);
                break;
            case 4:
                listM123518e = C41062e.m123518e(ErrorEvent.e0.BLUETOOTH);
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                listM123518e = C41062e.m123518e(ErrorEvent.e0.CELLULAR);
                break;
            case 11:
                listM123518e = C41062e.m123518e(ErrorEvent.e0.OTHER);
                break;
            case 12:
                listM123518e = C41063f.m123527n();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new ErrorEvent.Connectivity(o0Var, listM123518e, null, (networkInfo.getCellularTechnology() == null && networkInfo.getCarrierName() == null) ? null : new ErrorEvent.Cellular(networkInfo.getCellularTechnology(), networkInfo.getCarrierName()), 4, null);
    }

    @NotNull
    /* renamed from: k */
    public static final ErrorEvent.g0 m80848k(@NotNull EnumC87231j enumC87231j) {
        Intrinsics.checkNotNullParameter(enumC87231j, "<this>");
        switch (a.f99859a[enumC87231j.ordinal()]) {
            case 1:
                return ErrorEvent.g0.GET;
            case 2:
                return ErrorEvent.g0.POST;
            case 3:
                return ErrorEvent.g0.HEAD;
            case 4:
                return ErrorEvent.g0.PUT;
            case 5:
                return ErrorEvent.g0.DELETE;
            case 6:
                return ErrorEvent.g0.PATCH;
            case 7:
                return ErrorEvent.g0.TRACE;
            case 8:
                return ErrorEvent.g0.OPTIONS;
            case 9:
                return ErrorEvent.g0.CONNECT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: l */
    public static final ErrorEvent.s m80849l(@NotNull EnumC8118c enumC8118c) {
        Intrinsics.checkNotNullParameter(enumC8118c, "<this>");
        switch (a.f99865g[enumC8118c.ordinal()]) {
            case 1:
                return ErrorEvent.s.MOBILE;
            case 2:
                return ErrorEvent.s.TABLET;
            case 3:
                return ErrorEvent.s.TV;
            case 4:
                return ErrorEvent.s.DESKTOP;
            case 5:
                return ErrorEvent.s.GAMING_CONSOLE;
            case 6:
                return ErrorEvent.s.BOT;
            case 7:
                return ErrorEvent.s.OTHER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: m */
    public static final ErrorEvent.m0 m80850m(@NotNull C27269i.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        switch (a.f99866h[cVar.ordinal()]) {
            case 1:
                return ErrorEvent.m0.USER_APP_LAUNCH;
            case 2:
                return ErrorEvent.m0.INACTIVITY_TIMEOUT;
            case 3:
                return ErrorEvent.m0.MAX_DURATION;
            case 4:
                return ErrorEvent.m0.EXPLICIT_STOP;
            case 5:
                return ErrorEvent.m0.BACKGROUND_LAUNCH;
            case 6:
                return ErrorEvent.m0.PREWARM;
            case 7:
                return ErrorEvent.m0.FROM_NON_INTERACTIVE_SESSION;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: n */
    public static final LongTaskEvent.Connectivity m80851n(@NotNull NetworkInfo networkInfo) {
        List listM123518e;
        Intrinsics.checkNotNullParameter(networkInfo, "<this>");
        LongTaskEvent.d0 d0Var = m80842e(networkInfo) ? LongTaskEvent.d0.CONNECTED : LongTaskEvent.d0.NOT_CONNECTED;
        switch (a.f99864f[networkInfo.getConnectivity().ordinal()]) {
            case 1:
                listM123518e = C41062e.m123518e(LongTaskEvent.s.ETHERNET);
                break;
            case 2:
                listM123518e = C41062e.m123518e(LongTaskEvent.s.WIFI);
                break;
            case 3:
                listM123518e = C41062e.m123518e(LongTaskEvent.s.WIMAX);
                break;
            case 4:
                listM123518e = C41062e.m123518e(LongTaskEvent.s.BLUETOOTH);
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                listM123518e = C41062e.m123518e(LongTaskEvent.s.CELLULAR);
                break;
            case 11:
                listM123518e = C41062e.m123518e(LongTaskEvent.s.OTHER);
                break;
            case 12:
                listM123518e = C41063f.m123527n();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new LongTaskEvent.Connectivity(d0Var, listM123518e, null, (networkInfo.getCellularTechnology() == null && networkInfo.getCarrierName() == null) ? null : new LongTaskEvent.Cellular(networkInfo.getCellularTechnology(), networkInfo.getCarrierName()), 4, null);
    }

    @NotNull
    /* renamed from: o */
    public static final LongTaskEvent.o m80852o(@NotNull EnumC8118c enumC8118c) {
        Intrinsics.checkNotNullParameter(enumC8118c, "<this>");
        switch (a.f99865g[enumC8118c.ordinal()]) {
            case 1:
                return LongTaskEvent.o.MOBILE;
            case 2:
                return LongTaskEvent.o.TABLET;
            case 3:
                return LongTaskEvent.o.TV;
            case 4:
                return LongTaskEvent.o.DESKTOP;
            case 5:
                return LongTaskEvent.o.GAMING_CONSOLE;
            case 6:
                return LongTaskEvent.o.BOT;
            case 7:
                return LongTaskEvent.o.OTHER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: p */
    public static final LongTaskEvent.c0 m80853p(@NotNull C27269i.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        switch (a.f99866h[cVar.ordinal()]) {
            case 1:
                return LongTaskEvent.c0.USER_APP_LAUNCH;
            case 2:
                return LongTaskEvent.c0.INACTIVITY_TIMEOUT;
            case 3:
                return LongTaskEvent.c0.MAX_DURATION;
            case 4:
                return LongTaskEvent.c0.EXPLICIT_STOP;
            case 5:
                return LongTaskEvent.c0.BACKGROUND_LAUNCH;
            case 6:
                return LongTaskEvent.c0.PREWARM;
            case 7:
                return LongTaskEvent.c0.FROM_NON_INTERACTIVE_SESSION;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: q */
    public static final ResourceEvent.z m80854q(@NotNull String str, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String upperCase = str.toUpperCase(US);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return ResourceEvent.z.valueOf(upperCase);
        } catch (IllegalArgumentException e14) {
            InterfaceC6448a.b.m28026b(internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new b(str), e14, false, null, 48, null);
            return null;
        }
    }

    @NotNull
    /* renamed from: r */
    public static final ResourceEvent.Connectivity m80855r(@NotNull NetworkInfo networkInfo) {
        List listM123518e;
        Intrinsics.checkNotNullParameter(networkInfo, "<this>");
        ResourceEvent.o0 o0Var = m80842e(networkInfo) ? ResourceEvent.o0.CONNECTED : ResourceEvent.o0.NOT_CONNECTED;
        switch (a.f99864f[networkInfo.getConnectivity().ordinal()]) {
            case 1:
                listM123518e = C41062e.m123518e(ResourceEvent.x.ETHERNET);
                break;
            case 2:
                listM123518e = C41062e.m123518e(ResourceEvent.x.WIFI);
                break;
            case 3:
                listM123518e = C41062e.m123518e(ResourceEvent.x.WIMAX);
                break;
            case 4:
                listM123518e = C41062e.m123518e(ResourceEvent.x.BLUETOOTH);
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                listM123518e = C41062e.m123518e(ResourceEvent.x.CELLULAR);
                break;
            case 11:
                listM123518e = C41062e.m123518e(ResourceEvent.x.OTHER);
                break;
            case 12:
                listM123518e = C41063f.m123527n();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new ResourceEvent.Connectivity(o0Var, listM123518e, null, (networkInfo.getCellularTechnology() == null && networkInfo.getCarrierName() == null) ? null : new ResourceEvent.Cellular(networkInfo.getCellularTechnology(), networkInfo.getCarrierName()), 4, null);
    }

    @NotNull
    /* renamed from: s */
    public static final ResourceEvent.y m80856s(@NotNull EnumC87231j enumC87231j) {
        Intrinsics.checkNotNullParameter(enumC87231j, "<this>");
        switch (a.f99859a[enumC87231j.ordinal()]) {
            case 1:
                return ResourceEvent.y.GET;
            case 2:
                return ResourceEvent.y.POST;
            case 3:
                return ResourceEvent.y.HEAD;
            case 4:
                return ResourceEvent.y.PUT;
            case 5:
                return ResourceEvent.y.DELETE;
            case 6:
                return ResourceEvent.y.PATCH;
            case 7:
                return ResourceEvent.y.TRACE;
            case 8:
                return ResourceEvent.y.OPTIONS;
            case 9:
                return ResourceEvent.y.CONNECT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: t */
    public static final ResourceEvent.q m80857t(@NotNull EnumC8118c enumC8118c) {
        Intrinsics.checkNotNullParameter(enumC8118c, "<this>");
        switch (a.f99865g[enumC8118c.ordinal()]) {
            case 1:
                return ResourceEvent.q.MOBILE;
            case 2:
                return ResourceEvent.q.TABLET;
            case 3:
                return ResourceEvent.q.TV;
            case 4:
                return ResourceEvent.q.DESKTOP;
            case 5:
                return ResourceEvent.q.GAMING_CONSOLE;
            case 6:
                return ResourceEvent.q.BOT;
            case 7:
                return ResourceEvent.q.OTHER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: u */
    public static final ResourceEvent.m0 m80858u(@NotNull C27269i.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        switch (a.f99866h[cVar.ordinal()]) {
            case 1:
                return ResourceEvent.m0.USER_APP_LAUNCH;
            case 2:
                return ResourceEvent.m0.INACTIVITY_TIMEOUT;
            case 3:
                return ResourceEvent.m0.MAX_DURATION;
            case 4:
                return ResourceEvent.m0.EXPLICIT_STOP;
            case 5:
                return ResourceEvent.m0.BACKGROUND_LAUNCH;
            case 6:
                return ResourceEvent.m0.PREWARM;
            case 7:
                return ResourceEvent.m0.FROM_NON_INTERACTIVE_SESSION;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: v */
    public static final ErrorEvent.b0 m80859v(@NotNull EnumC87226e enumC87226e) {
        Intrinsics.checkNotNullParameter(enumC87226e, "<this>");
        switch (a.f99861c[enumC87226e.ordinal()]) {
            case 1:
                return ErrorEvent.b0.NETWORK;
            case 2:
                return ErrorEvent.b0.SOURCE;
            case 3:
                return ErrorEvent.b0.CONSOLE;
            case 4:
                return ErrorEvent.b0.LOGGER;
            case 5:
                return ErrorEvent.b0.AGENT;
            case 6:
                return ErrorEvent.b0.WEBVIEW;
            case 7:
                return ErrorEvent.b0.CUSTOM;
            case 8:
                return ErrorEvent.b0.REPORT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: w */
    public static final ErrorEvent.n0 m80860w(@NotNull EnumC6538k enumC6538k) {
        Intrinsics.checkNotNullParameter(enumC6538k, "<this>");
        switch (a.f99862d[enumC6538k.ordinal()]) {
            case 1:
                return ErrorEvent.n0.ANDROID;
            case 2:
                return ErrorEvent.n0.BROWSER;
            case 3:
                return ErrorEvent.n0.REACT_NATIVE;
            case 4:
                return ErrorEvent.n0.FLUTTER;
            case 5:
                return ErrorEvent.n0.NDK;
            case 6:
                return ErrorEvent.n0.NDK_IL2CPP;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: x */
    public static final ActionEvent.d m80861x(@NotNull EnumC87224c enumC87224c) {
        Intrinsics.checkNotNullParameter(enumC87224c, "<this>");
        switch (a.f99863e[enumC87224c.ordinal()]) {
            case 1:
                return ActionEvent.d.TAP;
            case 2:
                return ActionEvent.d.SCROLL;
            case 3:
                return ActionEvent.d.SWIPE;
            case 4:
                return ActionEvent.d.CLICK;
            case 5:
                return ActionEvent.d.BACK;
            case 6:
                return ActionEvent.d.CUSTOM;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: y */
    public static final ResourceEvent.l0 m80862y(@NotNull EnumC87230i enumC87230i) {
        Intrinsics.checkNotNullParameter(enumC87230i, "<this>");
        switch (a.f99860b[enumC87230i.ordinal()]) {
            case 1:
                return ResourceEvent.l0.BEACON;
            case 2:
                return ResourceEvent.l0.FETCH;
            case 3:
                return ResourceEvent.l0.XHR;
            case 4:
                return ResourceEvent.l0.DOCUMENT;
            case 5:
                return ResourceEvent.l0.IMAGE;
            case 6:
                return ResourceEvent.l0.JS;
            case 7:
                return ResourceEvent.l0.FONT;
            case 8:
                return ResourceEvent.l0.CSS;
            case 9:
                return ResourceEvent.l0.MEDIA;
            case 10:
                return ResourceEvent.l0.NATIVE;
            case 11:
            case 12:
                return ResourceEvent.l0.OTHER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: z */
    public static final ViewEvent.Connectivity m80863z(@NotNull NetworkInfo networkInfo) {
        List listM123518e;
        Intrinsics.checkNotNullParameter(networkInfo, "<this>");
        ViewEvent.v0 v0Var = m80842e(networkInfo) ? ViewEvent.v0.CONNECTED : ViewEvent.v0.NOT_CONNECTED;
        switch (a.f99864f[networkInfo.getConnectivity().ordinal()]) {
            case 1:
                listM123518e = C41062e.m123518e(ViewEvent.d0.ETHERNET);
                break;
            case 2:
                listM123518e = C41062e.m123518e(ViewEvent.d0.WIFI);
                break;
            case 3:
                listM123518e = C41062e.m123518e(ViewEvent.d0.WIMAX);
                break;
            case 4:
                listM123518e = C41062e.m123518e(ViewEvent.d0.BLUETOOTH);
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                listM123518e = C41062e.m123518e(ViewEvent.d0.CELLULAR);
                break;
            case 11:
                listM123518e = C41062e.m123518e(ViewEvent.d0.OTHER);
                break;
            case 12:
                listM123518e = C41063f.m123527n();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new ViewEvent.Connectivity(v0Var, listM123518e, null, (networkInfo.getCellularTechnology() == null && networkInfo.getCarrierName() == null) ? null : new ViewEvent.Cellular(networkInfo.getCellularTechnology(), networkInfo.getCarrierName()), 4, null);
    }
}
