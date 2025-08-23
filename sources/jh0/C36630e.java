package jh0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import fh0.EnumC27274n;
import java.util.Map;
import jh0.InterfaceC36626a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mf0.EnumC52160d;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewEndedMetricDispatcher.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001\u0010B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J-\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, m122960d2 = {"Ljh0/e;", "Ljh0/h;", "Lfh0/n;", "viewType", "Lbf0/a;", "internalLogger", "Lmf0/d;", "instrumentationType", "", "samplingRate", "<init>", "(Lfh0/n;Lbf0/a;Lmf0/d;F)V", "Ljh0/g;", "invState", "tnsState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljh0/g;Ljh0/g;)V", "", "newDuration", "b", "(J)V", "newLoadingTime", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "", "", "e", "(Ljh0/g;Ljh0/g;)Ljava/util/Map;", "d", "Lfh0/n;", "Lbf0/a;", "Lmf0/d;", "F", "Ljava/lang/Long;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, PhoneLaunchActivity.TAG, "loadingTime", "", "g", "Z", "metricSent", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jh0.e */
/* loaded from: classes17.dex */
public final class C36630e implements InterfaceC36633h {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC27274n viewType;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: c, reason: from kotlin metadata */
    public final EnumC52160d instrumentationType;

    /* renamed from: d, reason: from kotlin metadata */
    public final float samplingRate;

    /* renamed from: e, reason: from kotlin metadata */
    public Long duration;

    /* renamed from: f, reason: from kotlin metadata */
    public Long loadingTime;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean metricSent;

    /* compiled from: ViewEndedMetricDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\"\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0017\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\u0012*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\u0014\u001a\u00028\u00002\b\u0010\u0015\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010#\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010$\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b$\u0010!R\u0014\u0010%\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010&\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b&\u0010!R\u0014\u0010'\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010!R\u0014\u0010(\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b(\u0010!R\u0014\u0010)\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b)\u0010!R\u0014\u0010*\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b*\u0010!R\u0014\u0010+\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b+\u0010!R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010!R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010!R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010!R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010!R\u0014\u00100\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010!R\u0014\u00101\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010!R\u0014\u00102\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010!R\u0014\u00103\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010!R\u0014\u00104\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010!R\u0014\u00105\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010!R\u0014\u00106\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010!R\u0014\u00107\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010!R\u0014\u00108\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010!R\u0014\u00109\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010!R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010!R\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010!R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010!R\u0014\u0010=\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010!R\u0014\u0010>\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b>\u0010!¨\u0006?"}, m122960d2 = {"Ljh0/e$a;", "", "<init>", "()V", "Lfh0/n;", "viewType", "", "e", "(Lfh0/n;)Ljava/lang/String;", "Ljh0/f;", "config", "g", "(Ljh0/f;)Ljava/lang/String;", "Ljh0/a;", "reason", PhoneLaunchActivity.TAG, "(Ljh0/a;)Ljava/lang/String;", "K", "V", "", Element.JSON_PROPERTY_KEY, "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)V", "Lmf0/d;", "instrumentationType", "d", "(Lmf0/d;)Ljava/lang/String;", "", "DEFAULT_SAMPLE_RATE", "F", "KEY_CONFIG", "Ljava/lang/String;", "KEY_DURATION", "KEY_INSTRUMENTATION_TYPE", "KEY_INTERACTION_TO_NEXT_VIEW", "KEY_LOADING_TIME", "KEY_METRIC_TYPE", "KEY_NO_VALUE_REASON", "KEY_RUM_VIEW_ENDED", "KEY_TIME_TO_NETWORK_SETTLED", "KEY_VALUE", "KEY_VIEW_TYPE", "VALUE_APPLICATION_LAUNCH", "VALUE_BACKGROUND", "VALUE_CUSTOM", "VALUE_DISABLED", "VALUE_INSTRUMENTATION_TYPE_ACTIVITY", "VALUE_INSTRUMENTATION_TYPE_COMPOSE", "VALUE_INSTRUMENTATION_TYPE_FRAGMENT", "VALUE_INSTRUMENTATION_TYPE_MANUAL", "VALUE_METRIC_TYPE", "VALUE_NOT_SETTLED_YET", "VALUE_NO_ACTION", "VALUE_NO_ELIGIBLE_ACTION", "VALUE_NO_INITIAL_RESOURCES", "VALUE_NO_PREVIOUS_VIEW", "VALUE_NO_RESOURCES", "VALUE_TIME_BASED_CUSTOM", "VALUE_TIME_BASED_DEFAULT", "VALUE_UNKNOWN", "VIEW_ENDED_MESSAGE", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jh0.e$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: ViewEndedMetricDispatcher.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: jh0.e$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89839a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f140679a;

            /* renamed from: b */
            public static final /* synthetic */ int[] f140680b;

            /* renamed from: c */
            public static final /* synthetic */ int[] f140681c;

            /* renamed from: d */
            public static final /* synthetic */ int[] f140682d;

            /* renamed from: e */
            public static final /* synthetic */ int[] f140683e;

            static {
                int[] iArr = new int[EnumC27274n.values().length];
                try {
                    iArr[EnumC27274n.NONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC27274n.FOREGROUND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC27274n.BACKGROUND.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC27274n.APPLICATION_LAUNCH.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f140679a = iArr;
                int[] iArr2 = new int[EnumC36631f.values().length];
                try {
                    iArr2[EnumC36631f.DISABLED.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[EnumC36631f.CUSTOM.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[EnumC36631f.TIME_BASED_DEFAULT.ordinal()] = 3;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[EnumC36631f.TIME_BASED_CUSTOM.ordinal()] = 4;
                } catch (NoSuchFieldError unused8) {
                }
                f140680b = iArr2;
                int[] iArr3 = new int[EnumC52160d.values().length];
                try {
                    iArr3[EnumC52160d.COMPOSE.ordinal()] = 1;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr3[EnumC52160d.MANUAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr3[EnumC52160d.ACTIVITY.ordinal()] = 3;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr3[EnumC52160d.FRAGMENT.ordinal()] = 4;
                } catch (NoSuchFieldError unused12) {
                }
                f140681c = iArr3;
                int[] iArr4 = new int[InterfaceC36626a.a.values().length];
                try {
                    iArr4[InterfaceC36626a.a.UNKNOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr4[InterfaceC36626a.a.NO_PREVIOUS_VIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr4[InterfaceC36626a.a.NO_ACTION.ordinal()] = 3;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr4[InterfaceC36626a.a.NO_ELIGIBLE_ACTION.ordinal()] = 4;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr4[InterfaceC36626a.a.DISABLED.ordinal()] = 5;
                } catch (NoSuchFieldError unused17) {
                }
                f140682d = iArr4;
                int[] iArr5 = new int[InterfaceC36626a.b.values().length];
                try {
                    iArr5[InterfaceC36626a.b.UNKNOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr5[InterfaceC36626a.b.NOT_SETTLED_YET.ordinal()] = 2;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr5[InterfaceC36626a.b.NO_RESOURCES.ordinal()] = 3;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr5[InterfaceC36626a.b.NO_INITIAL_RESOURCES.ordinal()] = 4;
                } catch (NoSuchFieldError unused21) {
                }
                f140683e = iArr5;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final <K, V> void m109467c(Map<K, V> map, K k14, V v14) {
            if (v14 != null) {
                map.put(k14, v14);
            }
        }

        /* renamed from: d */
        public final String m109468d(EnumC52160d instrumentationType) {
            int i14 = instrumentationType == null ? -1 : C89839a.f140681c[instrumentationType.ordinal()];
            if (i14 == -1) {
                return "manual";
            }
            if (i14 == 1) {
                return "compose";
            }
            if (i14 == 2) {
                return "manual";
            }
            if (i14 == 3) {
                return "activity";
            }
            if (i14 == 4) {
                return "fragment";
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        /* renamed from: e */
        public final String m109469e(@NotNull EnumC27274n viewType) {
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            int i14 = C89839a.f140679a[viewType.ordinal()];
            if (i14 == 1 || i14 == 2) {
                return C20312i.a.f69510m;
            }
            if (i14 == 3) {
                return "background";
            }
            if (i14 == 4) {
                return "application_launch";
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        /* renamed from: f */
        public final String m109470f(InterfaceC36626a reason) {
            if (reason == null) {
                return "unknown";
            }
            if (reason instanceof InterfaceC36626a.a) {
                int i14 = C89839a.f140682d[((InterfaceC36626a.a) reason).ordinal()];
                if (i14 == 1) {
                    return "unknown";
                }
                if (i14 == 2) {
                    return "no_previous_view";
                }
                if (i14 == 3) {
                    return "no_action";
                }
                if (i14 == 4) {
                    return "no_eligible_action";
                }
                if (i14 == 5) {
                    return "disabled";
                }
                throw new NoWhenBranchMatchedException();
            }
            if (!(reason instanceof InterfaceC36626a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            int i15 = C89839a.f140683e[((InterfaceC36626a.b) reason).ordinal()];
            if (i15 == 1) {
                return "unknown";
            }
            if (i15 == 2) {
                return "not_settled_yet";
            }
            if (i15 == 3) {
                return "no_resources";
            }
            if (i15 == 4) {
                return "no_initial_resources";
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        /* renamed from: g */
        public final String m109471g(@NotNull EnumC36631f config) {
            Intrinsics.checkNotNullParameter(config, "config");
            int i14 = C89839a.f140680b[config.ordinal()];
            if (i14 == 1) {
                return "disabled";
            }
            if (i14 == 2) {
                return C20312i.a.f69510m;
            }
            if (i14 == 3) {
                return "time_based_default";
            }
            if (i14 == 4) {
                return "time_based_custom";
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    /* compiled from: ViewEndedMetricDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jh0.e$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f140684d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Trying to send 'view ended' more than once";
        }
    }

    /* compiled from: ViewEndedMetricDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jh0.e$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f140685d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "[Mobile Metric] RUM View Ended";
        }
    }

    public C36630e(@NotNull EnumC27274n viewType, @NotNull InterfaceC6448a internalLogger, EnumC52160d enumC52160d, float f14) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.viewType = viewType;
        this.internalLogger = internalLogger;
        this.instrumentationType = enumC52160d;
        this.samplingRate = f14;
    }

    @Override // jh0.InterfaceC36633h
    /* renamed from: a */
    public void mo109460a(@NotNull ViewInitializationMetricsState invState, @NotNull ViewInitializationMetricsState tnsState) {
        Intrinsics.checkNotNullParameter(invState, "invState");
        Intrinsics.checkNotNullParameter(tnsState, "tnsState");
        if (this.metricSent) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.TELEMETRY, b.f140684d, null, false, null, 56, null);
        } else {
            InterfaceC6448a.b.m28028d(this.internalLogger, c.f140685d, m109464e(invState, tnsState), this.samplingRate, null, 8, null);
            this.metricSent = true;
        }
    }

    @Override // jh0.InterfaceC36633h
    /* renamed from: b */
    public void mo109461b(long newDuration) {
        this.duration = Long.valueOf(newDuration);
    }

    @Override // jh0.InterfaceC36633h
    /* renamed from: c */
    public void mo109462c(long newLoadingTime) {
        this.loadingTime = Long.valueOf(newLoadingTime);
    }

    /* renamed from: d */
    public final Map<String, Object> m109463d(ViewInitializationMetricsState invState, ViewInitializationMetricsState tnsState) {
        Map mapM123581c = C41076s.m123581c();
        Companion companion = INSTANCE;
        companion.m109467c(mapM123581c, HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, this.duration);
        if (this.loadingTime != null) {
            Map mapM123581c2 = C41076s.m123581c();
            mapM123581c2.put("value", this.loadingTime);
            Unit unit = Unit.f159932a;
            mapM123581c.put("loading_time", C41076s.m123580b(mapM123581c2));
        }
        mapM123581c.put("view_type", companion.m109469e(this.viewType));
        Map mapM123581c3 = C41076s.m123581c();
        mapM123581c3.put("value", tnsState.getInitializationTime());
        mapM123581c3.put("config", companion.m109471g(tnsState.getConfig()));
        if (tnsState.getInitializationTime() == null) {
            companion.m109467c(mapM123581c3, "no_value_reason", companion.m109470f(tnsState.getNoValueReason()));
        }
        Unit unit2 = Unit.f159932a;
        mapM123581c.put("tns", C41076s.m123580b(mapM123581c3));
        Map mapM123581c4 = C41076s.m123581c();
        mapM123581c4.put("value", invState.getInitializationTime());
        mapM123581c4.put("config", companion.m109471g(invState.getConfig()));
        if (invState.getInitializationTime() == null) {
            companion.m109467c(mapM123581c4, "no_value_reason", companion.m109470f(invState.getNoValueReason()));
        }
        mapM123581c.put("inv", C41076s.m123580b(mapM123581c4));
        companion.m109467c(mapM123581c, "instrumentation_type", companion.m109468d(this.instrumentationType));
        return C41076s.m123580b(mapM123581c);
    }

    /* renamed from: e */
    public final Map<String, Object> m109464e(ViewInitializationMetricsState invState, ViewInitializationMetricsState tnsState) {
        Map mapM123581c = C41076s.m123581c();
        mapM123581c.put("metric_type", "rum view ended");
        mapM123581c.put("rve", m109463d(invState, tnsState));
        return C41076s.m123580b(mapM123581c);
    }

    public /* synthetic */ C36630e(EnumC27274n enumC27274n, InterfaceC6448a interfaceC6448a, EnumC52160d enumC52160d, float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC27274n, interfaceC6448a, (i14 & 4) != 0 ? null : enumC52160d, (i14 & 8) != 0 ? 0.75f : f14);
    }
}
