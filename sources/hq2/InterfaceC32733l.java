package hq2;

import bp2.DatePickerData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.search.utils.PackageEvent;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import io.ably.lib.transport.Defaults;
import iq2.EnumC35392w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.kl0;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import z10.LodgingSearchFormFragment;

/* compiled from: LodgingSearchFormInternalAction.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001: \u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\u0082\u0001 \"#$%&'()*+,-./0123456789:;<=>?@A¨\u0006B"}, m122960d2 = {"Lhq2/l;", "", "u", "t", "q", "n", Defaults.ABLY_VERSION_PARAM, "y", "m", "x", "o", "i", "j", "k", "l", "r", "e0", "f0", "e", "d", "p", "g", "c0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b0", "w", PhoneLaunchActivity.TAG, "d0", "s", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "z", "a0", "h", "Lhq2/l$a;", "Lhq2/l$b;", "Lhq2/l$c;", "Lhq2/l$d;", "Lhq2/l$e;", "Lhq2/l$f;", "Lhq2/l$g;", "Lhq2/l$h;", "Lhq2/l$i;", "Lhq2/l$j;", "Lhq2/l$k;", "Lhq2/l$l;", "Lhq2/l$m;", "Lhq2/l$n;", "Lhq2/l$o;", "Lhq2/l$p;", "Lhq2/l$q;", "Lhq2/l$r;", "Lhq2/l$s;", "Lhq2/l$t;", "Lhq2/l$u;", "Lhq2/l$v;", "Lhq2/l$w;", "Lhq2/l$x;", "Lhq2/l$y;", "Lhq2/l$z;", "Lhq2/l$a0;", "Lhq2/l$b0;", "Lhq2/l$c0;", "Lhq2/l$d0;", "Lhq2/l$e0;", "Lhq2/l$f0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.l */
/* loaded from: classes2.dex */
public interface InterfaceC32733l {

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$a;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$a */
    public static final /* data */ class a implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final a f123118a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -506389094;
        }

        @NotNull
        public String toString() {
            return "ClearPopularFilter";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0004\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$a0;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "", "isFullScreen", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$a0 */
    public static final class a0 implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean isFullScreen;

        public a0(boolean z14) {
            this.isFullScreen = z14;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$b;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lmd0/kl0;", "addCar", "<init>", "(Lmd0/kl0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/kl0;", "()Lmd0/kl0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$b */
    public static final class b implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final kl0 addCar;

        public b(@NotNull kl0 addCar) {
            Intrinsics.checkNotNullParameter(addCar, "addCar");
            this.addCar = addCar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final kl0 getAddCar() {
            return this.addCar;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$b0;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$b0 */
    public static final /* data */ class b0 implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final b0 f123121a = new b0();

        public boolean equals(Object other) {
            return this == other || (other instanceof b0);
        }

        public int hashCode() {
            return -1082896098;
        }

        @NotNull
        public String toString() {
            return "OnResetForm";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$c;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lmd0/kl0;", "addFlight", "<init>", "(Lmd0/kl0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/kl0;", "()Lmd0/kl0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$c */
    public static final class c implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final kl0 addFlight;

        public c(@NotNull kl0 addFlight) {
            Intrinsics.checkNotNullParameter(addFlight, "addFlight");
            this.addFlight = addFlight;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final kl0 getAddFlight() {
            return this.addFlight;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$c0;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$c0 */
    public static final /* data */ class c0 implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final c0 f123123a = new c0();

        public boolean equals(Object other) {
            return this == other || (other instanceof c0);
        }

        public int hashCode() {
            return -598128520;
        }

        @NotNull
        public String toString() {
            return "OnSearchButtonClicked";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$d;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lq10/i;", "selector", "<init>", "(Lq10/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/i;", "()Lq10/i;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$d */
    public static final class d implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        public final EGDSBasicTravelerSelectorFragment selector;

        public d(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
            this.selector = eGDSBasicTravelerSelectorFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSBasicTravelerSelectorFragment getSelector() {
            return this.selector;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$d0;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Liq2/w;", "screen", "<init>", "(Liq2/w;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liq2/w;", "()Liq2/w;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$d0 */
    public static final class d0 implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC35392w screen;

        public d0(@NotNull EnumC35392w screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            this.screen = screen;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC35392w getScreen() {
            return this.screen;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$e;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lq10/i;", "selector", "<init>", "(Lq10/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/i;", "()Lq10/i;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$e */
    public static final class e implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EGDSBasicTravelerSelectorFragment selector;

        public e(@NotNull EGDSBasicTravelerSelectorFragment selector) {
            Intrinsics.checkNotNullParameter(selector, "selector");
            this.selector = selector;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBasicTravelerSelectorFragment getSelector() {
            return this.selector;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$e0;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$e0 */
    public static final /* data */ class e0 implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final e0 f123127a = new e0();

        public boolean equals(Object other) {
            return this == other || (other instanceof e0);
        }

        public int hashCode() {
            return -2017445332;
        }

        @NotNull
        public String toString() {
            return "OnTravelerSelectorClicked";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$f;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$f */
    public static final /* data */ class f implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final f f123128a = new f();

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return 1159030046;
        }

        @NotNull
        public String toString() {
            return "OnClosePlayback";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$f0;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$f0 */
    public static final /* data */ class f0 implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final f0 f123129a = new f0();

        public boolean equals(Object other) {
            return this == other || (other instanceof f0);
        }

        public int hashCode() {
            return 904946375;
        }

        @NotNull
        public String toString() {
            return "OnTravelerSelectorClosed";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhq2/l$g;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lq10/s;", "selector", "", "exitAnimationInProgress", "<init>", "(Lq10/s;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/s;", "b", "()Lq10/s;", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$g */
    public static final class g implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        public final EGDSRoomsTravelerSelectorFragment selector;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean exitAnimationInProgress;

        public g(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, boolean z14) {
            this.selector = eGDSRoomsTravelerSelectorFragment;
            this.exitAnimationInProgress = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getExitAnimationInProgress() {
            return this.exitAnimationInProgress;
        }

        /* renamed from: b, reason: from getter */
        public final EGDSRoomsTravelerSelectorFragment getSelector() {
            return this.selector;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lhq2/l$h;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$h */
    public static final class h implements InterfaceC32733l {
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$i;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$i */
    public static final /* data */ class i implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final i f123132a = new i();

        public boolean equals(Object other) {
            return this == other || (other instanceof i);
        }

        public int hashCode() {
            return 1689438821;
        }

        @NotNull
        public String toString() {
            return "OnDateSelectorClicked";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$j;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$j */
    public static final /* data */ class j implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final j f123133a = new j();

        public boolean equals(Object other) {
            return this == other || (other instanceof j);
        }

        public int hashCode() {
            return -222402706;
        }

        @NotNull
        public String toString() {
            return "OnDateSelectorClosed";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$k;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lbp2/a;", "datePickerData", "<init>", "(Lbp2/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbp2/a;", "()Lbp2/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$k */
    public static final class k implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final DatePickerData datePickerData;

        public k(@NotNull DatePickerData datePickerData) {
            Intrinsics.checkNotNullParameter(datePickerData, "datePickerData");
            this.datePickerData = datePickerData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DatePickerData getDatePickerData() {
            return this.datePickerData;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$l;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$l */
    public static final /* data */ class l implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final l f123135a = new l();

        public boolean equals(Object other) {
            return this == other || (other instanceof l);
        }

        public int hashCode() {
            return 1175399332;
        }

        @NotNull
        public String toString() {
            return "OnDateSelectorWithFlexDates";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhq2/l$m;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestion", "", "isSmallScreen", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$m */
    public static final class m implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        public final SuggestionV4 suggestion;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isSmallScreen;

        public m(SuggestionV4 suggestionV4, boolean z14) {
            this.suggestion = suggestionV4;
            this.isSmallScreen = z14;
        }

        /* renamed from: a, reason: from getter */
        public final SuggestionV4 getSuggestion() {
            return this.suggestion;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsSmallScreen() {
            return this.isSmallScreen;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$n;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$n */
    public static final /* data */ class n implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final n f123138a = new n();

        public boolean equals(Object other) {
            return this == other || (other instanceof n);
        }

        public int hashCode() {
            return -1617156058;
        }

        @NotNull
        public String toString() {
            return "OnDestinationFieldClicked";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$o;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestion", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$o */
    public static final class o implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        public final SuggestionV4 suggestion;

        public o(SuggestionV4 suggestionV4) {
            this.suggestion = suggestionV4;
        }

        /* renamed from: a, reason: from getter */
        public final SuggestionV4 getSuggestion() {
            return this.suggestion;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhq2/l$p;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lq10/s;", "selector", "", "exitAnimationInProgress", "<init>", "(Lq10/s;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/s;", "b", "()Lq10/s;", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$p */
    public static final class p implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EGDSRoomsTravelerSelectorFragment selector;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean exitAnimationInProgress;

        public p(@NotNull EGDSRoomsTravelerSelectorFragment selector, boolean z14) {
            Intrinsics.checkNotNullParameter(selector, "selector");
            this.selector = selector;
            this.exitAnimationInProgress = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getExitAnimationInProgress() {
            return this.exitAnimationInProgress;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EGDSRoomsTravelerSelectorFragment getSelector() {
            return this.selector;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$q;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$q */
    public static final /* data */ class q implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final q f123142a = new q();

        public boolean equals(Object other) {
            return this == other || (other instanceof q);
        }

        public int hashCode() {
            return -1276548612;
        }

        @NotNull
        public String toString() {
            return PackageEvent.FALLBACK_LOADED;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhq2/l$r;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lbp2/a;", "datePickerData", "", "isSmallScreen", "<init>", "(Lbp2/a;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbp2/a;", "()Lbp2/a;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$r */
    public static final class r implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        public final DatePickerData datePickerData;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isSmallScreen;

        public r(DatePickerData datePickerData, boolean z14) {
            this.datePickerData = datePickerData;
            this.isSmallScreen = z14;
        }

        /* renamed from: a, reason: from getter */
        public final DatePickerData getDatePickerData() {
            return this.datePickerData;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsSmallScreen() {
            return this.isSmallScreen;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$s;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lhq2/f;", "formParams", "<init>", "(Lhq2/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhq2/f;", "()Lhq2/f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$s */
    public static final class s implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final LodgingInputFormParams formParams;

        public s(@NotNull LodgingInputFormParams formParams) {
            Intrinsics.checkNotNullParameter(formParams, "formParams");
            this.formParams = formParams;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingInputFormParams getFormParams() {
            return this.formParams;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$t;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lz10/q;", "formFragment", "<init>", "(Lz10/q;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lz10/q;", "()Lz10/q;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$t */
    public static final class t implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final LodgingSearchFormFragment formFragment;

        public t(@NotNull LodgingSearchFormFragment formFragment) {
            Intrinsics.checkNotNullParameter(formFragment, "formFragment");
            this.formFragment = formFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingSearchFormFragment getFormFragment() {
            return this.formFragment;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$u;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$u */
    public static final /* data */ class u implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final u f123147a = new u();

        public boolean equals(Object other) {
            return this == other || (other instanceof u);
        }

        public int hashCode() {
            return 829305882;
        }

        @NotNull
        public String toString() {
            return "OnLoadingStarted";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$v;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$v */
    public static final /* data */ class v implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final v f123148a = new v();

        public boolean equals(Object other) {
            return this == other || (other instanceof v);
        }

        public int hashCode() {
            return -845904382;
        }

        @NotNull
        public String toString() {
            return "OnLocationScreenClosed";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$w;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$w */
    public static final /* data */ class w implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final w f123149a = new w();

        public boolean equals(Object other) {
            return this == other || (other instanceof w);
        }

        public int hashCode() {
            return 285993018;
        }

        @NotNull
        public String toString() {
            return "OnOpenPlayback";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhq2/l$x;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestion", "", "isSmallScreen", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$x */
    public static final class x implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        public final SuggestionV4 suggestion;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isSmallScreen;

        public x(SuggestionV4 suggestionV4, boolean z14) {
            this.suggestion = suggestionV4;
            this.isSmallScreen = z14;
        }

        /* renamed from: a, reason: from getter */
        public final SuggestionV4 getSuggestion() {
            return this.suggestion;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsSmallScreen() {
            return this.isSmallScreen;
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhq2/l$y;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$y */
    public static final /* data */ class y implements InterfaceC32733l {

        /* renamed from: a */
        @NotNull
        public static final y f123152a = new y();

        public boolean equals(Object other) {
            return this == other || (other instanceof y);
        }

        public int hashCode() {
            return 484469256;
        }

        @NotNull
        public String toString() {
            return "OnOriginFieldClicked";
        }
    }

    /* compiled from: LodgingSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/l$z;", "Lhq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/InternalAction;", "", "isFullScreen", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hq2.l$z */
    public static final class z implements InterfaceC32733l {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean isFullScreen;

        public z(boolean z14) {
            this.isFullScreen = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsFullScreen() {
            return this.isFullScreen;
        }
    }
}
