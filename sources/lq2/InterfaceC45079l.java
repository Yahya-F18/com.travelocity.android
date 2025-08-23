package lq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import e20.PackagesSearchFormFragment;
import io.ably.lib.transport.Defaults;
import j10.EGDSOpenDatePickerActionFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import sb3.Option;

/* compiled from: PackagesSearchFormInternalAction.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0018\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u0082\u0001\u0018\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./01¨\u00062"}, m122960d2 = {"Llq2/l;", "", "l", "p", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "n", "i", Defaults.ABLY_VERSION_PARAM, "o", "j", "m", "h", "e", PhoneLaunchActivity.TAG, "g", "w", "x", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "k", "d", "u", "q", "r", "s", "t", "Llq2/l$a;", "Llq2/l$b;", "Llq2/l$c;", "Llq2/l$d;", "Llq2/l$e;", "Llq2/l$f;", "Llq2/l$g;", "Llq2/l$h;", "Llq2/l$i;", "Llq2/l$j;", "Llq2/l$k;", "Llq2/l$l;", "Llq2/l$m;", "Llq2/l$n;", "Llq2/l$o;", "Llq2/l$p;", "Llq2/l$q;", "Llq2/l$r;", "Llq2/l$s;", "Llq2/l$t;", "Llq2/l$u;", "Llq2/l$v;", "Llq2/l$w;", "Llq2/l$x;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.l */
/* loaded from: classes2.dex */
public interface InterfaceC45079l {

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Llq2/l$a;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Lq10/i;", "selector", "<init>", "(Lq10/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/i;", "()Lq10/i;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$a */
    public static final class a implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        public final EGDSBasicTravelerSelectorFragment selector;

        public a(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
            this.selector = eGDSBasicTravelerSelectorFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSBasicTravelerSelectorFragment getSelector() {
            return this.selector;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Llq2/l$b;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Lq10/i;", "selector", "<init>", "(Lq10/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/i;", "()Lq10/i;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$b */
    public static final class b implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EGDSBasicTravelerSelectorFragment selector;

        public b(@NotNull EGDSBasicTravelerSelectorFragment selector) {
            Intrinsics.checkNotNullParameter(selector, "selector");
            this.selector = selector;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBasicTravelerSelectorFragment getSelector() {
            return this.selector;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Llq2/l$c;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Lsb3/t;", "selectedOption", "<init>", "(Lsb3/t;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsb3/t;", "()Lsb3/t;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$c */
    public static final class c implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Option selectedOption;

        public c(@NotNull Option selectedOption) {
            Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
            this.selectedOption = selectedOption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Option getSelectedOption() {
            return this.selectedOption;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Llq2/l$d;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Lq10/s;", "selector", "", "exitAnimationInProgress", "<init>", "(Lq10/s;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/s;", "b", "()Lq10/s;", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$d */
    public static final class d implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        public final EGDSRoomsTravelerSelectorFragment selector;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean exitAnimationInProgress;

        public d(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, boolean z14) {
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

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$e;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$e */
    public static final /* data */ class e implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final e f181079a = new e();

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return -66373106;
        }

        @NotNull
        public String toString() {
            return "OnDatePickerClicked";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$f;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$f */
    public static final /* data */ class f implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final f f181080a = new f();

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return 1244978853;
        }

        @NotNull
        public String toString() {
            return "OnDatePickerClosed";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Llq2/l$g;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Lj10/q$b;", "datePicker", "<init>", "(Lj10/q$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lj10/q$b;", "()Lj10/q$b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$g */
    public static final class g implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        public final EGDSOpenDatePickerActionFragment.DatePicker datePicker;

        public g(EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
            this.datePicker = datePicker;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSOpenDatePickerActionFragment.DatePicker getDatePicker() {
            return this.datePicker;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Llq2/l$h;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "destination", "", "isSmallScreen", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$h */
    public static final class h implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        public final SuggestionV4 destination;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isSmallScreen;

        public h(SuggestionV4 suggestionV4, boolean z14) {
            this.destination = suggestionV4;
            this.isSmallScreen = z14;
        }

        /* renamed from: a, reason: from getter */
        public final SuggestionV4 getDestination() {
            return this.destination;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsSmallScreen() {
            return this.isSmallScreen;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$i;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$i */
    public static final /* data */ class i implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final i f181084a = new i();

        public boolean equals(Object other) {
            return this == other || (other instanceof i);
        }

        public int hashCode() {
            return 1674382529;
        }

        @NotNull
        public String toString() {
            return "OnDestinationLocationClicked";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$j;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$j */
    public static final /* data */ class j implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final j f181085a = new j();

        public boolean equals(Object other) {
            return this == other || (other instanceof j);
        }

        public int hashCode() {
            return -1469814382;
        }

        @NotNull
        public String toString() {
            return "OnDestinationLocationClosed";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Llq2/l$k;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Lq10/s;", "selector", "", "exitAnimationInProgress", "<init>", "(Lq10/s;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/s;", "b", "()Lq10/s;", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$k */
    public static final class k implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EGDSRoomsTravelerSelectorFragment selector;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean exitAnimationInProgress;

        public k(@NotNull EGDSRoomsTravelerSelectorFragment selector, boolean z14) {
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

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Llq2/l$l;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Le20/a;", "formFragment", "<init>", "(Le20/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le20/a;", "()Le20/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$l */
    public static final class l implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PackagesSearchFormFragment formFragment;

        public l(@NotNull PackagesSearchFormFragment formFragment) {
            Intrinsics.checkNotNullParameter(formFragment, "formFragment");
            this.formFragment = formFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackagesSearchFormFragment getFormFragment() {
            return this.formFragment;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Llq2/l$m;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "origin", "", "isSmallScreen", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$m */
    public static final class m implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        public final SuggestionV4 origin;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isSmallScreen;

        public m(SuggestionV4 suggestionV4, boolean z14) {
            this.origin = suggestionV4;
            this.isSmallScreen = z14;
        }

        /* renamed from: a, reason: from getter */
        public final SuggestionV4 getOrigin() {
            return this.origin;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsSmallScreen() {
            return this.isSmallScreen;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$n;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$n */
    public static final /* data */ class n implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final n f181091a = new n();

        public boolean equals(Object other) {
            return this == other || (other instanceof n);
        }

        public int hashCode() {
            return -2000380785;
        }

        @NotNull
        public String toString() {
            return "OnOriginLocationClicked";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$o;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$o */
    public static final /* data */ class o implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final o f181092a = new o();

        public boolean equals(Object other) {
            return this == other || (other instanceof o);
        }

        public int hashCode() {
            return 628402180;
        }

        @NotNull
        public String toString() {
            return "OnOriginLocationClosed";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Llq2/l$p;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$p */
    public static final class p implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        public final int selectedIndex;

        public p(int i14) {
            this.selectedIndex = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getSelectedIndex() {
            return this.selectedIndex;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Llq2/l$q;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "", "isChecked", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$q */
    public static final class q implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean isChecked;

        public q(boolean z14) {
            this.isChecked = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$r;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$r */
    public static final /* data */ class r implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final r f181095a = new r();

        public boolean equals(Object other) {
            return this == other || (other instanceof r);
        }

        public int hashCode() {
            return 688127758;
        }

        @NotNull
        public String toString() {
            return "OnPartialStayDatePickerClicked";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$s;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$s */
    public static final /* data */ class s implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final s f181096a = new s();

        public boolean equals(Object other) {
            return this == other || (other instanceof s);
        }

        public int hashCode() {
            return -393250395;
        }

        @NotNull
        public String toString() {
            return "OnPartialStayDatePickerClosed";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Llq2/l$t;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "Lj10/q$b;", "datePicker", "<init>", "(Lj10/q$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lj10/q$b;", "()Lj10/q$b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$t */
    public static final class t implements InterfaceC45079l {

        /* renamed from: a, reason: from kotlin metadata */
        public final EGDSOpenDatePickerActionFragment.DatePicker datePicker;

        public t(EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
            this.datePicker = datePicker;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSOpenDatePickerActionFragment.DatePicker getDatePicker() {
            return this.datePicker;
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$u;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$u */
    public static final /* data */ class u implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final u f181098a = new u();

        public boolean equals(Object other) {
            return this == other || (other instanceof u);
        }

        public int hashCode() {
            return -825616051;
        }

        @NotNull
        public String toString() {
            return "OnSearchButtonClickedInternal";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$v;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$v */
    public static final /* data */ class v implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final v f181099a = new v();

        public boolean equals(Object other) {
            return this == other || (other instanceof v);
        }

        public int hashCode() {
            return -766914471;
        }

        @NotNull
        public String toString() {
            return "OnSwapLocationsClicked";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$w;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$w */
    public static final /* data */ class w implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final w f181100a = new w();

        public boolean equals(Object other) {
            return this == other || (other instanceof w);
        }

        public int hashCode() {
            return 104371236;
        }

        @NotNull
        public String toString() {
            return "OnTravelerSelectorClicked";
        }
    }

    /* compiled from: PackagesSearchFormInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llq2/l$x;", "Llq2/l;", "Lcom/eg/shareduicomponents/searchtools/forms/packages/state/InternalAction;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq2.l$x */
    public static final /* data */ class x implements InterfaceC45079l {

        /* renamed from: a */
        @NotNull
        public static final x f181101a = new x();

        public boolean equals(Object other) {
            return this == other || (other instanceof x);
        }

        public int hashCode() {
            return 1250486735;
        }

        @NotNull
        public String toString() {
            return "OnTravelerSelectorClosed";
        }
    }
}
