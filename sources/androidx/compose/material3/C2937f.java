package androidx.compose.material3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p394l0.C42541b;
import p394l0.EnumC42542c;
import p396l2.C42759h;

/* compiled from: ColorScheme.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aø\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\u001e\u0010)\u001a\u00020\u0000*\u00020%2\u0006\u0010(\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a\u001a\u0010+\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a&\u0010/\u001a\u00020\u0000*\u00020%2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-H\u0001ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a\u001e\u00101\u001a\u00020\u0000*\u00020%2\u0006\u0010.\u001a\u00020-H\u0007ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001a\u001b\u00105\u001a\u00020\u0000*\u00020%2\u0006\u00104\u001a\u000203H\u0001¢\u0006\u0004\b5\u00106\" \u0010;\u001a\b\u0012\u0004\u0012\u00020%078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u00108\u001a\u0004\b9\u0010:\"\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020<078\u0006¢\u0006\f\n\u0004\b)\u00108\u001a\u0004\b=\u0010:\"\u0018\u00104\u001a\u00020\u0000*\u0002038AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "background", "onBackground", "surface", "onSurface", "surfaceVariant", "onSurfaceVariant", "surfaceTint", "inverseSurface", "inverseOnSurface", "error", "onError", "errorContainer", "onErrorContainer", "outline", "outlineVariant", "scrim", "surfaceBright", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "surfaceContainerLow", "surfaceContainerLowest", "surfaceDim", "Landroidx/compose/material3/e;", "g", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/e;", "backgroundColor", "b", "(Landroidx/compose/material3/e;J)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLandroidx/compose/runtime/a;I)J", "Ll2/h;", "elevation", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/e;JFLandroidx/compose/runtime/a;I)J", "i", "(Landroidx/compose/material3/e;F)J", "Ll0/c;", "value", "d", "(Landroidx/compose/material3/e;Ll0/c;)J", "Ln0/u1;", "Ln0/u1;", "e", "()Ln0/u1;", "LocalColorScheme", "", "getLocalTonalElevationEnabled", "LocalTonalElevationEnabled", PhoneLaunchActivity.TAG, "(Ll0/c;Landroidx/compose/runtime/a;I)J", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.f */
/* loaded from: classes.dex */
public final class C2937f {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<ColorScheme> f16813a = C53482q.m167590f(a.f16815d);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<Boolean> f16814b = C53482q.m167590f(b.f16816d);

    /* compiled from: ColorScheme.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material3/e;", "g", "()Landroidx/compose/material3/e;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.f$a */
    public static final class a extends Lambda implements Function0<ColorScheme> {

        /* renamed from: d */
        public static final a f16815d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final ColorScheme invoke() {
            return C2937f.m11710h(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 15, null);
        }
    }

    /* compiled from: ColorScheme.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.f$b */
    public static final class b extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final b f16816d = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* compiled from: ColorScheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.f$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16817a;

        static {
            int[] iArr = new int[EnumC42542c.values().length];
            try {
                iArr[EnumC42542c.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42542c.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC42542c.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC42542c.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC42542c.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC42542c.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC42542c.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC42542c.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC42542c.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC42542c.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC42542c.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC42542c.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC42542c.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC42542c.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC42542c.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC42542c.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC42542c.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC42542c.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumC42542c.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumC42542c.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumC42542c.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumC42542c.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumC42542c.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumC42542c.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumC42542c.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumC42542c.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[EnumC42542c.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[EnumC42542c.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[EnumC42542c.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[EnumC42542c.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[EnumC42542c.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[EnumC42542c.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[EnumC42542c.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[EnumC42542c.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[EnumC42542c.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[EnumC42542c.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            f16817a = iArr;
        }
    }

    /* renamed from: a */
    public static final long m11703a(@NotNull ColorScheme colorScheme, long j14, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1610977682, i14, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:895)");
        }
        boolean zBooleanValue = ((Boolean) interfaceC3048a.mo12231e(f16814b)).booleanValue();
        if (Color.m13122p(j14, colorScheme.getSurface()) && zBooleanValue) {
            j14 = m11711i(colorScheme, f14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return j14;
    }

    /* renamed from: b */
    public static final long m11704b(@NotNull ColorScheme colorScheme, long j14) {
        return Color.m13122p(j14, colorScheme.getPrimary()) ? colorScheme.getOnPrimary() : Color.m13122p(j14, colorScheme.getSecondary()) ? colorScheme.getOnSecondary() : Color.m13122p(j14, colorScheme.getTertiary()) ? colorScheme.getOnTertiary() : Color.m13122p(j14, colorScheme.getBackground()) ? colorScheme.getOnBackground() : Color.m13122p(j14, colorScheme.getError()) ? colorScheme.getOnError() : Color.m13122p(j14, colorScheme.getPrimaryContainer()) ? colorScheme.getOnPrimaryContainer() : Color.m13122p(j14, colorScheme.getSecondaryContainer()) ? colorScheme.getOnSecondaryContainer() : Color.m13122p(j14, colorScheme.getTertiaryContainer()) ? colorScheme.getOnTertiaryContainer() : Color.m13122p(j14, colorScheme.getErrorContainer()) ? colorScheme.getOnErrorContainer() : Color.m13122p(j14, colorScheme.getInverseSurface()) ? colorScheme.getInverseOnSurface() : Color.m13122p(j14, colorScheme.getSurface()) ? colorScheme.getOnSurface() : Color.m13122p(j14, colorScheme.getSurfaceVariant()) ? colorScheme.getOnSurfaceVariant() : Color.m13122p(j14, colorScheme.getSurfaceBright()) ? colorScheme.getOnSurface() : Color.m13122p(j14, colorScheme.getSurfaceContainer()) ? colorScheme.getOnSurface() : Color.m13122p(j14, colorScheme.getSurfaceContainerHigh()) ? colorScheme.getOnSurface() : Color.m13122p(j14, colorScheme.getSurfaceContainerHighest()) ? colorScheme.getOnSurface() : Color.m13122p(j14, colorScheme.getSurfaceContainerLow()) ? colorScheme.getOnSurface() : Color.m13122p(j14, colorScheme.getSurfaceContainerLowest()) ? colorScheme.getOnSurface() : Color.INSTANCE.m13138h();
    }

    /* renamed from: c */
    public static final long m11705c(long j14, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(509589638, i14, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:878)");
        }
        interfaceC3048a.mo12271u(-1680936624);
        long jM11704b = m11704b(C3004v.f17500a.m12077a(interfaceC3048a, 6), j14);
        if (jM11704b == 16) {
            jM11704b = ((Color) interfaceC3048a.mo12231e(C2972k.m11899a())).getValue();
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11704b;
    }

    /* renamed from: d */
    public static final long m11706d(@NotNull ColorScheme colorScheme, @NotNull EnumC42542c enumC42542c) {
        switch (c.f16817a[enumC42542c.ordinal()]) {
            case 1:
                return colorScheme.getBackground();
            case 2:
                return colorScheme.getError();
            case 3:
                return colorScheme.getErrorContainer();
            case 4:
                return colorScheme.getInverseOnSurface();
            case 5:
                return colorScheme.getInversePrimary();
            case 6:
                return colorScheme.getInverseSurface();
            case 7:
                return colorScheme.getOnBackground();
            case 8:
                return colorScheme.getOnError();
            case 9:
                return colorScheme.getOnErrorContainer();
            case 10:
                return colorScheme.getOnPrimary();
            case 11:
                return colorScheme.getOnPrimaryContainer();
            case 12:
                return colorScheme.getOnSecondary();
            case 13:
                return colorScheme.getOnSecondaryContainer();
            case 14:
                return colorScheme.getOnSurface();
            case 15:
                return colorScheme.getOnSurfaceVariant();
            case 16:
                return colorScheme.getSurfaceTint();
            case 17:
                return colorScheme.getOnTertiary();
            case 18:
                return colorScheme.getOnTertiaryContainer();
            case 19:
                return colorScheme.getOutline();
            case 20:
                return colorScheme.getOutlineVariant();
            case 21:
                return colorScheme.getPrimary();
            case 22:
                return colorScheme.getPrimaryContainer();
            case ConnectionResult.API_DISABLED /* 23 */:
                return colorScheme.getScrim();
            case 24:
                return colorScheme.getSecondary();
            case 25:
                return colorScheme.getSecondaryContainer();
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                return colorScheme.getSurface();
            case 27:
                return colorScheme.getSurfaceVariant();
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                return colorScheme.getSurfaceBright();
            case 29:
                return colorScheme.getSurfaceContainer();
            case 30:
                return colorScheme.getSurfaceContainerHigh();
            case 31:
                return colorScheme.getSurfaceContainerHighest();
            case 32:
                return colorScheme.getSurfaceContainerLow();
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                return colorScheme.getSurfaceContainerLowest();
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                return colorScheme.getSurfaceDim();
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                return colorScheme.getTertiary();
            case 36:
                return colorScheme.getTertiaryContainer();
            default:
                return Color.INSTANCE.m13138h();
        }
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC53500u1<ColorScheme> m11707e() {
        return f16813a;
    }

    @JvmName
    /* renamed from: f */
    public static final long m11708f(@NotNull EnumC42542c enumC42542c, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-810780884, i14, -1, "androidx.compose.material3.<get-value> (ColorScheme.kt:1009)");
        }
        long jM11706d = m11706d(C3004v.f17500a.m12077a(interfaceC3048a, 6), enumC42542c);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11706d;
    }

    @NotNull
    /* renamed from: g */
    public static final ColorScheme m11709g(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, long j28, long j29, long j34, long j35, long j36, long j37, long j38, long j39, long j44, long j45, long j46, long j47, long j48, long j49, long j54, long j55, long j56, long j57, long j58, long j59, long j64, long j65, long j66, long j67, long j68, long j69) {
        return new ColorScheme(j14, j15, j16, j17, j18, j19, j24, j25, j26, j27, j28, j29, j34, j35, j36, j37, j38, j39, j44, j45, j46, j47, j48, j49, j54, j55, j56, j57, j58, j59, j69, j64, j65, j66, j67, j68, null);
    }

    /* renamed from: h */
    public static /* synthetic */ ColorScheme m11710h(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, long j28, long j29, long j34, long j35, long j36, long j37, long j38, long j39, long j44, long j45, long j46, long j47, long j48, long j49, long j54, long j55, long j56, long j57, long j58, long j59, long j64, long j65, long j66, long j67, long j68, long j69, int i14, int i15, Object obj) {
        long jM133942t = (i14 & 1) != 0 ? C42541b.f169057a.m133942t() : j14;
        long jM133932j = (i14 & 2) != 0 ? C42541b.f169057a.m133932j() : j15;
        long jM133943u = (i14 & 4) != 0 ? C42541b.f169057a.m133943u() : j16;
        long jM133933k = (i14 & 8) != 0 ? C42541b.f169057a.m133933k() : j17;
        long jM133927e = (i14 & 16) != 0 ? C42541b.f169057a.m133927e() : j18;
        long jM133945w = (i14 & 32) != 0 ? C42541b.f169057a.m133945w() : j19;
        long jM133934l = (i14 & 64) != 0 ? C42541b.f169057a.m133934l() : j24;
        long jM133946x = (i14 & 128) != 0 ? C42541b.f169057a.m133946x() : j25;
        long j74 = jM133942t;
        long jM133935m = (i14 & 256) != 0 ? C42541b.f169057a.m133935m() : j26;
        long jM133921H = (i14 & 512) != 0 ? C42541b.f169057a.m133921H() : j27;
        long jM133938p = (i14 & 1024) != 0 ? C42541b.f169057a.m133938p() : j28;
        long jM133922I = (i14 & 2048) != 0 ? C42541b.f169057a.m133922I() : j29;
        long jM133939q = (i14 & 4096) != 0 ? C42541b.f169057a.m133939q() : j34;
        long jM133923a = (i14 & Segment.SIZE) != 0 ? C42541b.f169057a.m133923a() : j35;
        long jM133929g = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? C42541b.f169057a.m133929g() : j36;
        long jM133947y = (i14 & 32768) != 0 ? C42541b.f169057a.m133947y() : j37;
        long jM133936n = (i14 & 65536) != 0 ? C42541b.f169057a.m133936n() : j38;
        long jM133920G = (i14 & 131072) != 0 ? C42541b.f169057a.m133920G() : j39;
        long jM133937o = (i14 & 262144) != 0 ? C42541b.f169057a.m133937o() : j44;
        long j75 = (i14 & 524288) != 0 ? j74 : j45;
        long jM133928f = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? C42541b.f169057a.m133928f() : j46;
        long jM133926d = (i14 & 2097152) != 0 ? C42541b.f169057a.m133926d() : j47;
        long jM133924b = (i14 & 4194304) != 0 ? C42541b.f169057a.m133924b() : j48;
        long jM133930h = (i14 & 8388608) != 0 ? C42541b.f169057a.m133930h() : j49;
        long jM133925c = (i14 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? C42541b.f169057a.m133925c() : j54;
        long jM133931i = (i14 & 33554432) != 0 ? C42541b.f169057a.m133931i() : j55;
        long jM133940r = (i14 & 67108864) != 0 ? C42541b.f169057a.m133940r() : j56;
        long jM133941s = (i14 & 134217728) != 0 ? C42541b.f169057a.m133941s() : j57;
        long jM133944v = (i14 & 268435456) != 0 ? C42541b.f169057a.m133944v() : j58;
        long jM133948z = (i14 & 536870912) != 0 ? C42541b.f169057a.m133948z() : j59;
        long jM133914A = (i14 & 1073741824) != 0 ? C42541b.f169057a.m133914A() : j64;
        long jM133915B = (i14 & Integer.MIN_VALUE) != 0 ? C42541b.f169057a.m133915B() : j65;
        long jM133916C = (i15 & 1) != 0 ? C42541b.f169057a.m133916C() : j66;
        long jM133917D = (i15 & 2) != 0 ? C42541b.f169057a.m133917D() : j67;
        long jM133918E = (i15 & 4) != 0 ? C42541b.f169057a.m133918E() : j68;
        if ((i15 & 8) != 0) {
            j69 = C42541b.f169057a.m133919F();
        }
        return m11709g(j74, jM133932j, jM133943u, jM133933k, jM133927e, jM133945w, jM133934l, jM133946x, jM133935m, jM133921H, jM133938p, jM133922I, jM133939q, jM133923a, jM133929g, jM133947y, jM133936n, jM133920G, jM133937o, j75, jM133928f, jM133926d, jM133924b, jM133930h, jM133925c, jM133931i, jM133940r, jM133941s, jM133944v, jM133948z, jM133914A, jM133915B, jM133916C, jM133917D, jM133918E, j69);
    }

    /* renamed from: i */
    public static final long m11711i(@NotNull ColorScheme colorScheme, float f14) {
        if (C42759h.m134764r(f14, C42759h.m134762p(0))) {
            return colorScheme.getSurface();
        }
        return ColorKt.m279780compositeOverOWjLjI(Color.m13120n(colorScheme.getSurfaceTint(), ((((float) Math.log(f14 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface());
    }
}
