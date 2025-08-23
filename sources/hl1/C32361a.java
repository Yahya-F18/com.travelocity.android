package hl1;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import il1.AgeSelectorData;
import il1.BookingServicingStepperData;
import il1.BookingServicingTravelerStepInputData;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingCustomTriggerTravelerSelectorFragment;
import sb3.Option;

/* compiled from: BookingServicingLodgingChangeVM.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0093\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\u00172\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\"J\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010\"J\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010\"J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\"J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\"J\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\"J\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\"J\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010\"J\u001d\u0010.\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0012¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R/\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00109R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00109R(\u0010E\u001a\b\u0012\u0004\u0012\u00020>0=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010L\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010P\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010G\u001a\u0004\bN\u0010I\"\u0004\bO\u0010KR\"\u0010T\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010G\u001a\u0004\bR\u0010I\"\u0004\bS\u0010KR\"\u0010X\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010G\u001a\u0004\bV\u0010I\"\u0004\bW\u0010KR\"\u0010_\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010f\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010j\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010a\u001a\u0004\bh\u0010c\"\u0004\bi\u0010eR\u0016\u0010l\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u00109R\u001c\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020p0=8\u0006¢\u0006\f\n\u0004\bq\u0010@\u001a\u0004\br\u0010BR\u001d\u0010v\u001a\b\u0012\u0004\u0012\u00020>0=8\u0006¢\u0006\f\n\u0004\bt\u0010@\u001a\u0004\bu\u0010BR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00040=8\u0006¢\u0006\f\n\u0004\bw\u0010@\u001a\u0004\bx\u0010BR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00040=8\u0006¢\u0006\f\n\u0004\bz\u0010@\u001a\u0004\b{\u0010BR\u001c\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020~0}8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R#\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020~0\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R%\u0010\u0089\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00060}8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0080\u0001R+\u0010\u008c\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00060\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u0084\u0001\u001a\u0006\b\u008b\u0001\u0010\u0086\u0001R.\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\b\u008d\u0001\u0010n\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0094\u0001"}, m122960d2 = {"Lhl1/a;", "Landroidx/lifecycle/d1;", "Lre/b4;", "data", "", "adultCount", "", "childAges", "Lkotlin/Function2;", "", "doneButtonAction", "minAdultsPerRoom", "maxTravelerLimit", "minChildrenPerRoom", "maxChildrenPerRoom", "<init>", "(Lre/b4;ILjava/util/List;Lkotlin/jvm/functions/Function2;IIII)V", "age", "Lsb3/t;", "o3", "(I)Lsb3/t;", "Lre/b4$a;", "count", "Lil1/b;", "r3", "(Ljava/util/List;I)Lil1/b;", "Lil1/a;", "p3", "(Ljava/util/List;)Lil1/a;", "", "youngestChildAgeText", "q3", "(Ljava/lang/String;)Ljava/util/List;", "R3", "()V", "S3", "T3", "I3", "J3", "K3", "L3", "M3", "O3", "N3", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "option", "P3", "(ILsb3/t;)V", "d", "Lre/b4;", "x3", "()Lre/b4;", "e", "Lkotlin/jvm/functions/Function2;", "getDoneButtonAction", "()Lkotlin/jvm/functions/Function2;", PhoneLaunchActivity.TAG, "I", "g", "h", "i", "Ln0/i1;", "", "j", "Ln0/i1;", "y3", "()Ln0/i1;", "setDoneButtonEnabled", "(Ln0/i1;)V", "doneButtonEnabled", "k", "Ljava/lang/String;", "G3", "()Ljava/lang/String;", "setToolBarTitle", "(Ljava/lang/String;)V", "toolBarTitle", "l", "z3", "setDoneLabel", "doneLabel", "m", "F3", "setToolBarIconLabel", "toolBarIconLabel", "n", "E3", "setSelectorAccessibility", "selectorAccessibility", "o", "Lil1/a;", "t3", "()Lil1/a;", "setAgeSelectorData", "(Lil1/a;)V", "ageSelectorData", "p", "Lil1/b;", "s3", "()Lil1/b;", "setAdultStepperModel", "(Lil1/b;)V", "adultStepperModel", "q", "w3", "setChildStepperModel", "childStepperModel", "r", "initialAdults", "s", "Ljava/util/List;", "initialChildren", "Lhl1/a$a;", "t", "H3", "travelerSelectorState", "u", "v3", "changeTravelersState", Defaults.ABLY_VERSION_PARAM, "A3", "maxAdultCount", "w", "B3", "maxChildCount", "Law3/e0;", "Lil1/d;", "x", "Law3/e0;", "_basicData", "Law3/s0;", "y", "Law3/s0;", "u3", "()Law3/s0;", "basicData", "z", "_selectedAges", "A", "D3", "selectedAges", "B", "C3", "()Ljava/util/List;", "Q3", "(Ljava/util/List;)V", UrlParamsAndKeys.optionsParam, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hl1.a */
/* loaded from: classes18.dex */
public final class C32361a extends AbstractC4086d1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<Option>> selectedAges;

    /* renamed from: B, reason: from kotlin metadata */
    public List<Option> options;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final BookingServicingCustomTriggerTravelerSelectorFragment data;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<Integer, List<Integer>, Unit> doneButtonAction;

    /* renamed from: f, reason: from kotlin metadata */
    public final int minAdultsPerRoom;

    /* renamed from: g, reason: from kotlin metadata */
    public final int maxTravelerLimit;

    /* renamed from: h, reason: from kotlin metadata */
    public final int minChildrenPerRoom;

    /* renamed from: i, reason: from kotlin metadata */
    public final int maxChildrenPerRoom;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Boolean> doneButtonEnabled;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String toolBarTitle;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String doneLabel;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public String toolBarIconLabel;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String selectorAccessibility;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public AgeSelectorData ageSelectorData;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public BookingServicingStepperData adultStepperModel;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public BookingServicingStepperData childStepperModel;

    /* renamed from: r, reason: from kotlin metadata */
    public int initialAdults;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public List<Integer> initialChildren;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<a> travelerSelectorState;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> changeTravelersState;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Integer> maxAdultCount;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Integer> maxChildCount;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<BookingServicingTravelerStepInputData> _basicData;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<BookingServicingTravelerStepInputData> basicData;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<Option>> _selectedAges;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: BookingServicingLodgingChangeVM.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lhl1/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hl1.a$a */
    public static final class a {

        /* renamed from: d */
        public static final a f121719d = new a("OPEN", 0);

        /* renamed from: e */
        public static final a f121720e = new a("CLOSED", 1);

        /* renamed from: f */
        public static final /* synthetic */ a[] f121721f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f121722g;

        static {
            a[] aVarArrM95815a = m95815a();
            f121721f = aVarArrM95815a;
            f121722g = EnumEntriesKt.m123683a(aVarArrM95815a);
        }

        public a(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ a[] m95815a() {
            return new a[]{f121719d, f121720e};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f121721f.clone();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    public C32361a(@NotNull BookingServicingCustomTriggerTravelerSelectorFragment data, int i14, @NotNull List<Integer> childAges, @NotNull Function2<? super Integer, ? super List<Integer>, Unit> doneButtonAction, int i15, int i16, int i17, int i18) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(childAges, "childAges");
        Intrinsics.checkNotNullParameter(doneButtonAction, "doneButtonAction");
        this.data = data;
        this.doneButtonAction = doneButtonAction;
        this.minAdultsPerRoom = i15;
        this.maxTravelerLimit = i16;
        this.minChildrenPerRoom = i17;
        this.maxChildrenPerRoom = i18;
        Boolean bool = Boolean.FALSE;
        this.doneButtonEnabled = C53513x2.m167685f(bool, null, 2, null);
        this.toolBarTitle = "";
        this.doneLabel = "";
        this.toolBarIconLabel = "";
        this.selectorAccessibility = "";
        this.initialAdults = i14;
        this.initialChildren = childAges;
        this.travelerSelectorState = C53513x2.m167685f(a.f121720e, null, 2, null);
        this.changeTravelersState = C53513x2.m167685f(bool, null, 2, null);
        this.maxAdultCount = C53513x2.m167685f(Integer.valueOf(i16 - this.initialChildren.size()), null, 2, null);
        this.maxChildCount = C53513x2.m167685f(Integer.valueOf(i18), null, 2, null);
        InterfaceC5597e0<BookingServicingTravelerStepInputData> interfaceC5597e0M25784a = C5629u0.m25784a(new BookingServicingTravelerStepInputData(this.initialAdults, this.initialChildren));
        this._basicData = interfaceC5597e0M25784a;
        this.basicData = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<List<Option>> interfaceC5597e0M25784a2 = C5629u0.m25784a(C41063f.m123527n());
        this._selectedAges = interfaceC5597e0M25784a2;
        this.selectedAges = C5608k.m25678b(interfaceC5597e0M25784a2);
        for (BookingServicingCustomTriggerTravelerSelectorFragment.Selector selector : data.m199435b()) {
            String key = selector.getGraphqlPair().getKey();
            switch (key.hashCode()) {
                case -705911742:
                    if (key.equals("roomPicker.toolBarTitle")) {
                        this.toolBarTitle = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case -440107475:
                    if (key.equals("roomPicker.doneLabel")) {
                        this.doneLabel = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case 429305193:
                    if (key.equals("roomPicker.accessibility")) {
                        this.selectorAccessibility = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case 907850469:
                    if (key.equals("roomPicker.toolBarIconLabel")) {
                        this.toolBarIconLabel = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
            }
        }
        List<BookingServicingCustomTriggerTravelerSelectorFragment.Selector> listM199435b = this.data.m199435b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM199435b) {
            if (StringsKt.m130301U(((BookingServicingCustomTriggerTravelerSelectorFragment.Selector) obj).getGraphqlPair().getKey(), "childrenAges", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        this.ageSelectorData = m95804p3(arrayList);
        List<BookingServicingCustomTriggerTravelerSelectorFragment.Selector> listM199435b2 = this.data.m199435b();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM199435b2) {
            if (StringsKt.m130301U(((BookingServicingCustomTriggerTravelerSelectorFragment.Selector) obj2).getGraphqlPair().getKey(), "adultsStepInput", false, 2, null)) {
                arrayList2.add(obj2);
            }
        }
        this.adultStepperModel = m95806r3(arrayList2, this.initialAdults);
        List<BookingServicingCustomTriggerTravelerSelectorFragment.Selector> listM199435b3 = this.data.m199435b();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listM199435b3) {
            if (StringsKt.m130301U(((BookingServicingCustomTriggerTravelerSelectorFragment.Selector) obj3).getGraphqlPair().getKey(), "childrenStepInput", false, 2, null)) {
                arrayList3.add(obj3);
            }
        }
        this.childStepperModel = m95806r3(arrayList3, this.initialChildren.size());
        int i19 = this.maxChildrenPerRoom;
        int i24 = this.maxTravelerLimit;
        if (i19 >= i24) {
            this.maxChildCount.setValue(Integer.valueOf(i24 - this.initialAdults));
        }
        m95802T3();
        this.changeTravelersState.setValue(Boolean.TRUE);
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC53449i1<Integer> m95783A3() {
        return this.maxAdultCount;
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC53449i1<Integer> m95784B3() {
        return this.maxChildCount;
    }

    @NotNull
    /* renamed from: C3 */
    public final List<Option> m95785C3() {
        List<Option> list = this.options;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w(UrlParamsAndKeys.optionsParam);
        return null;
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC5625s0<List<Option>> m95786D3() {
        return this.selectedAges;
    }

    @NotNull
    /* renamed from: E3, reason: from getter */
    public final String getSelectorAccessibility() {
        return this.selectorAccessibility;
    }

    @NotNull
    /* renamed from: F3, reason: from getter */
    public final String getToolBarIconLabel() {
        return this.toolBarIconLabel;
    }

    @NotNull
    /* renamed from: G3, reason: from getter */
    public final String getToolBarTitle() {
        return this.toolBarTitle;
    }

    @NotNull
    /* renamed from: H3 */
    public final InterfaceC53449i1<a> m95790H3() {
        return this.travelerSelectorState;
    }

    /* renamed from: I3 */
    public final void m95791I3() {
        BookingServicingTravelerStepInputData value;
        BookingServicingTravelerStepInputData bookingServicingTravelerStepInputData;
        if (this._basicData.getValue().getAdults() == this.maxTravelerLimit) {
            return;
        }
        InterfaceC5597e0<BookingServicingTravelerStepInputData> interfaceC5597e0 = this._basicData;
        do {
            value = interfaceC5597e0.getValue();
            bookingServicingTravelerStepInputData = value;
        } while (!interfaceC5597e0.compareAndSet(value, BookingServicingTravelerStepInputData.m104349b(bookingServicingTravelerStepInputData, bookingServicingTravelerStepInputData.getAdults() + 1, null, 2, null)));
        if (this.maxChildCount.getValue().intValue() + this.maxAdultCount.getValue().intValue() >= this.maxTravelerLimit) {
            this.maxChildCount.setValue(Integer.valueOf(r0.getValue().intValue() - 1));
        }
        m95802T3();
    }

    /* renamed from: J3 */
    public final void m95792J3() {
        BookingServicingTravelerStepInputData value;
        BookingServicingTravelerStepInputData bookingServicingTravelerStepInputDataM104349b;
        if (this._basicData.getValue().getAdults() == this.minAdultsPerRoom) {
            return;
        }
        InterfaceC5597e0<BookingServicingTravelerStepInputData> interfaceC5597e0 = this._basicData;
        do {
            value = interfaceC5597e0.getValue();
            bookingServicingTravelerStepInputDataM104349b = value;
            if (bookingServicingTravelerStepInputDataM104349b.getAdults() != 0) {
                bookingServicingTravelerStepInputDataM104349b = BookingServicingTravelerStepInputData.m104349b(bookingServicingTravelerStepInputDataM104349b, bookingServicingTravelerStepInputDataM104349b.getAdults() - 1, null, 2, null);
            }
        } while (!interfaceC5597e0.compareAndSet(value, bookingServicingTravelerStepInputDataM104349b));
        if (this.maxChildCount.getValue().intValue() + this.maxAdultCount.getValue().intValue() <= this.maxTravelerLimit) {
            InterfaceC53449i1<Integer> interfaceC53449i1 = this.maxChildCount;
            interfaceC53449i1.setValue(Integer.valueOf(interfaceC53449i1.getValue().intValue() + 1));
        }
        m95802T3();
    }

    /* renamed from: K3 */
    public final void m95793K3() {
        BookingServicingTravelerStepInputData value;
        BookingServicingTravelerStepInputData bookingServicingTravelerStepInputData;
        if (this._basicData.getValue().m104352d().size() == this.maxTravelerLimit) {
            return;
        }
        InterfaceC5597e0<BookingServicingTravelerStepInputData> interfaceC5597e0 = this._basicData;
        do {
            value = interfaceC5597e0.getValue();
            bookingServicingTravelerStepInputData = value;
        } while (!interfaceC5597e0.compareAndSet(value, BookingServicingTravelerStepInputData.m104349b(bookingServicingTravelerStepInputData, 0, CollectionsKt.m123319V0(bookingServicingTravelerStepInputData.m104352d(), C41062e.m123518e(0)), 1, null)));
        if (this.maxChildCount.getValue().intValue() + this.maxAdultCount.getValue().intValue() >= this.maxChildrenPerRoom) {
            InterfaceC53449i1<Integer> interfaceC53449i1 = this.maxAdultCount;
            interfaceC53449i1.setValue(Integer.valueOf(interfaceC53449i1.getValue().intValue() - 1));
        }
        m95802T3();
    }

    /* renamed from: L3 */
    public final void m95794L3() {
        BookingServicingTravelerStepInputData value;
        BookingServicingTravelerStepInputData bookingServicingTravelerStepInputDataM104349b;
        if (this._basicData.getValue().getAdults() == this.minChildrenPerRoom) {
            return;
        }
        InterfaceC5597e0<BookingServicingTravelerStepInputData> interfaceC5597e0 = this._basicData;
        do {
            value = interfaceC5597e0.getValue();
            bookingServicingTravelerStepInputDataM104349b = value;
            if (!bookingServicingTravelerStepInputDataM104349b.m104352d().isEmpty()) {
                bookingServicingTravelerStepInputDataM104349b = BookingServicingTravelerStepInputData.m104349b(bookingServicingTravelerStepInputDataM104349b, 0, bookingServicingTravelerStepInputDataM104349b.m104352d().subList(0, bookingServicingTravelerStepInputDataM104349b.m104352d().size() - 1), 1, null);
            }
        } while (!interfaceC5597e0.compareAndSet(value, bookingServicingTravelerStepInputDataM104349b));
        if (this.maxChildCount.getValue().intValue() + this.maxAdultCount.getValue().intValue() <= this.maxChildrenPerRoom) {
            InterfaceC53449i1<Integer> interfaceC53449i1 = this.maxAdultCount;
            interfaceC53449i1.setValue(Integer.valueOf(interfaceC53449i1.getValue().intValue() + 1));
        }
        m95802T3();
    }

    /* renamed from: M3 */
    public final void m95795M3() {
        this.doneButtonAction.invoke(Integer.valueOf(this.basicData.getValue().getAdults()), this.basicData.getValue().m104352d());
        this.initialAdults = this._basicData.getValue().getAdults();
        this.initialChildren = this._basicData.getValue().m104352d();
        m95802T3();
        m95797O3();
    }

    /* renamed from: N3 */
    public final void m95796N3() {
        this.travelerSelectorState.setValue(a.f121719d);
    }

    /* renamed from: O3 */
    public final void m95797O3() {
        BookingServicingTravelerStepInputData value;
        InterfaceC5597e0<BookingServicingTravelerStepInputData> interfaceC5597e0 = this._basicData;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, value.m104350a(this.initialAdults, this.initialChildren)));
        m95802T3();
        this.travelerSelectorState.setValue(a.f121720e);
    }

    /* renamed from: P3 */
    public final void m95798P3(int index, @NotNull Option option) {
        BookingServicingTravelerStepInputData value;
        BookingServicingTravelerStepInputData bookingServicingTravelerStepInputData;
        List listT1;
        Intrinsics.checkNotNullParameter(option, "option");
        if (index >= this._basicData.getValue().m104352d().size()) {
            return;
        }
        InterfaceC5597e0<BookingServicingTravelerStepInputData> interfaceC5597e0 = this._basicData;
        do {
            value = interfaceC5597e0.getValue();
            bookingServicingTravelerStepInputData = value;
            listT1 = CollectionsKt.m123358t1(bookingServicingTravelerStepInputData.m104352d());
            listT1.set(index, Integer.valueOf(Integer.parseInt(option.getIdentifier())));
        } while (!interfaceC5597e0.compareAndSet(value, BookingServicingTravelerStepInputData.m104349b(bookingServicingTravelerStepInputData, 0, listT1, 1, null)));
        m95802T3();
    }

    /* renamed from: Q3 */
    public final void m95799Q3(@NotNull List<Option> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.options = list;
    }

    /* renamed from: R3 */
    public final void m95800R3() {
        this.doneButtonEnabled.setValue(Boolean.valueOf((this._basicData.getValue().getAdults() == this.initialAdults && Intrinsics.m123810e(this._basicData.getValue().m104352d(), this.initialChildren)) ? false : true));
    }

    /* renamed from: S3 */
    public final void m95801S3() {
        if (this._basicData.getValue().m104352d().size() + this._basicData.getValue().getAdults() == this.maxTravelerLimit) {
            this.maxChildCount.setValue(Integer.valueOf(this._basicData.getValue().m104352d().size()));
            this.maxAdultCount.setValue(Integer.valueOf(this._basicData.getValue().getAdults()));
        } else {
            this.maxChildCount.setValue(Integer.valueOf(this.maxChildrenPerRoom));
            this.maxAdultCount.setValue(Integer.valueOf(this.maxTravelerLimit));
        }
    }

    /* renamed from: T3 */
    public final void m95802T3() {
        List<Option> value;
        ArrayList arrayList;
        InterfaceC5597e0<List<Option>> interfaceC5597e0 = this._selectedAges;
        do {
            value = interfaceC5597e0.getValue();
            List<Integer> listM104352d = this.basicData.getValue().m104352d();
            arrayList = new ArrayList(C41064g.m123540y(listM104352d, 10));
            Iterator<T> it = listM104352d.iterator();
            while (it.hasNext()) {
                arrayList.add(m95803o3(((Number) it.next()).intValue()));
            }
        } while (!interfaceC5597e0.compareAndSet(value, arrayList));
        m95801S3();
        m95800R3();
    }

    /* renamed from: o3 */
    public final Option m95803o3(int age) {
        Object next;
        Iterator<T> it = m95785C3().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((Option) next).getIdentifier(), String.valueOf(age))) {
                break;
            }
        }
        Option option = (Option) next;
        return option == null ? new Option("{0}", "{0}") : option;
    }

    /* renamed from: p3 */
    public final AgeSelectorData m95804p3(List<BookingServicingCustomTriggerTravelerSelectorFragment.Selector> data) {
        String value = "";
        String value2 = "";
        String value3 = value2;
        for (BookingServicingCustomTriggerTravelerSelectorFragment.Selector selector : data) {
            String key = selector.getGraphqlPair().getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -2134706976) {
                if (iHashCode != -1558994261) {
                    if (iHashCode == 1926748200 && key.equals("roomPicker.room.childrenAges.selectChildAgeLabel")) {
                        value2 = selector.getGraphqlPair().getValue();
                    }
                } else if (key.equals("roomPicker.room.childrenAges.youngestChildAgeText")) {
                    value = selector.getGraphqlPair().getValue();
                }
            } else if (key.equals("roomPicker.room.childrenAges.childAgeUpdatedLiveAnnounce")) {
                value3 = selector.getGraphqlPair().getValue();
            }
        }
        m95799Q3(m95805q3(value));
        return new AgeSelectorData(value2, m95785C3(), value, value3);
    }

    /* renamed from: q3 */
    public final List<Option> m95805q3(String youngestChildAgeText) {
        ArrayList arrayList = new ArrayList();
        if (youngestChildAgeText.length() > 0) {
            arrayList.add(new Option(youngestChildAgeText, "0"));
        }
        for (int i14 = 1; i14 < 18; i14++) {
            arrayList.add(new Option(String.valueOf(i14), String.valueOf(i14)));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: r3 */
    public final BookingServicingStepperData m95806r3(List<BookingServicingCustomTriggerTravelerSelectorFragment.Selector> data, int count) {
        String value = "";
        String value2 = null;
        String value3 = null;
        String value4 = null;
        for (BookingServicingCustomTriggerTravelerSelectorFragment.Selector selector : data) {
            String key = selector.getGraphqlPair().getKey();
            switch (key.hashCode()) {
                case -2123794270:
                    if (key.equals("roomPicker.room.adultsStepInput.decreaseText")) {
                        value4 = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case -1630396919:
                    if (key.equals("roomPicker.room.childrenStepInput.caption")) {
                        value2 = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case -858595252:
                    if (key.equals("roomPicker.room.childrenStepInput.increaseText")) {
                        value3 = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case -763407557:
                    if (key.equals("roomPicker.room.childrenStepInput.title")) {
                        value = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case -471073722:
                    if (key.equals("roomPicker.room.adultsStepInput.increaseText")) {
                        value3 = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case 1310846415:
                    if (key.equals("roomPicker.room.adultsStepInput.caption")) {
                        value2 = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case 1760320641:
                    if (key.equals("roomPicker.room.adultsStepInput.title")) {
                        value = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
                case 1783651496:
                    if (key.equals("roomPicker.room.childrenStepInput.decreaseText")) {
                        value4 = selector.getGraphqlPair().getValue();
                        break;
                    } else {
                        break;
                    }
            }
        }
        return new BookingServicingStepperData(count, value, value2, value3, value4);
    }

    @NotNull
    /* renamed from: s3, reason: from getter */
    public final BookingServicingStepperData getAdultStepperModel() {
        return this.adultStepperModel;
    }

    @NotNull
    /* renamed from: t3, reason: from getter */
    public final AgeSelectorData getAgeSelectorData() {
        return this.ageSelectorData;
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5625s0<BookingServicingTravelerStepInputData> m95809u3() {
        return this.basicData;
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC53449i1<Boolean> m95810v3() {
        return this.changeTravelersState;
    }

    @NotNull
    /* renamed from: w3, reason: from getter */
    public final BookingServicingStepperData getChildStepperModel() {
        return this.childStepperModel;
    }

    @NotNull
    /* renamed from: x3, reason: from getter */
    public final BookingServicingCustomTriggerTravelerSelectorFragment getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC53449i1<Boolean> m95813y3() {
        return this.doneButtonEnabled;
    }

    @NotNull
    /* renamed from: z3, reason: from getter */
    public final String getDoneLabel() {
        return this.doneLabel;
    }
}
