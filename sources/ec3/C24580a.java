package ec3;

import cc3.EnumC7844b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dc3.C21614a;
import dc3.InterfaceC21615b;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81223a;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: DynamicSelectionState.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b4\b\u0001\u0018\u0000 F2\u00020\u0001:\u0001\u001bB\u009d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00126\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n\u0012<\u0010\u0015\u001a8\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\"J\u001d\u0010%\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010+RD\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010,RJ\u0010\u0015\u001a8\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010,R+\u00103\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R+\u00108\u001a\u00020\b2\u0006\u0010-\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010.\u001a\u0004\b5\u00106\"\u0004\b7\u0010\"R+\u0010<\u001a\u00020\b2\u0006\u0010-\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010.\u001a\u0004\b:\u00106\"\u0004\b;\u0010\"R+\u0010?\u001a\u00020\b2\u0006\u0010-\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010.\u001a\u0004\b=\u00106\"\u0004\b>\u0010\"R\u0014\u0010A\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u00100R\u0014\u0010C\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u00106R\u0014\u0010D\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00106R\u0014\u0010E\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u00106¨\u0006G"}, m122960d2 = {"Lec3/a;", "Lec3/d;", "Lec3/c;", "initialSelection", "Lcc3/b;", "selectionMode", "Ldc3/b;", "selectionCalculationStrategy", "", "isStartEndRangeSameDateEnabled", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "oldSelection", "newSelection", "", "onSelectionChanged", "Ljava/time/LocalDate;", "selectedDate", "", "newSelectedDates", "confirmSelectionChange", "<init>", "(Lec3/c;Lcc3/b;Ldc3/b;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "date", "d", "(Ljava/time/LocalDate;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "(Ljava/time/LocalDate;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "isSelected", "i", "(Z)V", PhoneLaunchActivity.TAG, "newSelectionDates", "p", "(Ljava/util/List;)Z", "Lcc3/b;", "b", "()Lcc3/b;", "Ldc3/b;", "Z", "Lkotlin/jvm/functions/Function2;", "<set-?>", "Ln0/i1;", "o", "()Lec3/c;", "u", "(Lec3/c;)V", "_selection", "g", "n", "()Z", "t", "_isStartSelected", "h", "l", "r", "_isEndSelected", "m", "s", "_isSameDateAsStartAndEndSelected", "getSelection", "selection", "q", "isStartSelected", "isEndSelected", "isSameDateAsStartAndEndSelected", "j", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ec3.a */
/* loaded from: classes7.dex */
public final class C24580a implements InterfaceC24583d {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC7844b selectionMode;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21615b selectionCalculationStrategy;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isStartEndRangeSameDateEnabled;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function2<Selection, Selection, Unit> onSelectionChanged;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<LocalDate, List<LocalDate>, Boolean> confirmSelectionChange;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _selection;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _isStartSelected;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _isEndSelected;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _isSameDateAsStartAndEndSelected;

    /* compiled from: DynamicSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008f\u0001\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00122<\u0010\f\u001a8\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u000426\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec3/a$a;", "", "<init>", "()V", "Lkotlin/Function2;", "Ljava/time/LocalDate;", "Lkotlin/ParameterName;", "name", "selectedDate", "", "newSelectedDates", "", "confirmSelectionChange", "Lec3/c;", "oldSelection", "newSelection", "", "onSelectionChanged", "Lx0/k;", "Lec3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lx0/k;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ec3.a$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: DynamicSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lx0/m;", "Lec3/a;", "raw", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lec3/a;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ec3.a$a$a, reason: collision with other inner class name */
        public static final class C89658a extends Lambda implements Function2<InterfaceC81235m, C24580a, List<? extends Object>> {

            /* renamed from: d */
            public static final C89658a f87573d = new C89658a();

            public C89658a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Object> invoke(@NotNull InterfaceC81235m listSaver, @NotNull C24580a raw) {
                Intrinsics.checkNotNullParameter(listSaver, "$this$listSaver");
                Intrinsics.checkNotNullParameter(raw, "raw");
                EnumC7844b selectionMode = raw.getSelectionMode();
                List<LocalDate> listM72622b = raw.getSelection().m72622b();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM72622b, 10));
                Iterator<T> it = listM72622b.iterator();
                while (it.hasNext()) {
                    arrayList.add(((LocalDate) it.next()).toString());
                }
                return C41063f.m123530q(selectionMode, arrayList, Boolean.valueOf(raw.getSelection().getStartEndRangeSameDate()), Boolean.valueOf(raw.isStartEndRangeSameDateEnabled), raw.selectionCalculationStrategy);
            }
        }

        /* compiled from: DynamicSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "restored", "Lec3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lec3/a;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ec3.a$a$b */
        public static final class b extends Lambda implements Function1<List<? extends Object>, C24580a> {

            /* renamed from: d */
            public final /* synthetic */ Function2<Selection, Selection, Unit> f87574d;

            /* renamed from: e */
            public final /* synthetic */ Function2<LocalDate, List<LocalDate>, Boolean> f87575e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function2<? super Selection, ? super Selection, Unit> function2, Function2<? super LocalDate, ? super List<LocalDate>, Boolean> function22) {
                super(1);
                this.f87574d = function2;
                this.f87575e = function22;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C24580a invoke(@NotNull List<? extends Object> restored) {
                List listM123527n;
                Intrinsics.checkNotNullParameter(restored, "restored");
                Object obj = restored.get(0);
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.expediagroup.egds.components.core.model.calendar.selection.SelectionMode");
                EnumC7844b enumC7844b = (EnumC7844b) obj;
                Object obj2 = restored.get(1);
                List list = obj2 instanceof List ? (List) obj2 : null;
                if (list != null) {
                    List list2 = list;
                    listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        listM123527n.add(LocalDate.parse((String) it.next()));
                    }
                } else {
                    listM123527n = null;
                }
                if (listM123527n == null) {
                    listM123527n = C41063f.m123527n();
                }
                Object obj3 = restored.get(2);
                Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                Selection selection = new Selection(listM123527n, bool != null ? bool.booleanValue() : false);
                Object obj4 = restored.get(3);
                Boolean bool2 = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
                Object obj5 = restored.get(4);
                InterfaceC21615b interfaceC21615b = obj5 instanceof InterfaceC21615b ? (InterfaceC21615b) obj5 : null;
                if (interfaceC21615b == null) {
                    interfaceC21615b = C21614a.f74754d;
                }
                return new C24580a(selection, enumC7844b, interfaceC21615b, zBooleanValue, this.f87574d, this.f87575e);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C24580a, Object> m72618a(@NotNull Function2<? super LocalDate, ? super List<LocalDate>, Boolean> confirmSelectionChange, @NotNull Function2<? super Selection, ? super Selection, Unit> onSelectionChanged) {
            Intrinsics.checkNotNullParameter(confirmSelectionChange, "confirmSelectionChange");
            Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
            return C81223a.m256787a(C89658a.f87573d, new b(onSelectionChanged, confirmSelectionChange));
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C24580a(@NotNull Selection initialSelection, @NotNull EnumC7844b selectionMode, @NotNull InterfaceC21615b selectionCalculationStrategy, boolean z14, @NotNull Function2<? super Selection, ? super Selection, Unit> onSelectionChanged, @NotNull Function2<? super LocalDate, ? super List<LocalDate>, Boolean> confirmSelectionChange) {
        Intrinsics.checkNotNullParameter(initialSelection, "initialSelection");
        Intrinsics.checkNotNullParameter(selectionMode, "selectionMode");
        Intrinsics.checkNotNullParameter(selectionCalculationStrategy, "selectionCalculationStrategy");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Intrinsics.checkNotNullParameter(confirmSelectionChange, "confirmSelectionChange");
        this.selectionMode = selectionMode;
        this.selectionCalculationStrategy = selectionCalculationStrategy;
        this.isStartEndRangeSameDateEnabled = z14;
        this.onSelectionChanged = onSelectionChanged;
        this.confirmSelectionChange = confirmSelectionChange;
        this._selection = C53513x2.m167685f(initialSelection, null, 2, null);
        Boolean bool = Boolean.FALSE;
        this._isStartSelected = C53513x2.m167685f(bool, null, 2, null);
        this._isEndSelected = C53513x2.m167685f(bool, null, 2, null);
        this._isSameDateAsStartAndEndSelected = C53513x2.m167685f(bool, null, 2, null);
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: a */
    public boolean mo72599a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        List<LocalDate> listM72622b = m72611o().m72622b();
        if (listM72622b.isEmpty()) {
            return false;
        }
        return Intrinsics.m123810e(date, CollectionsKt.firstOrNull(listM72622b)) || Intrinsics.m123810e(date, CollectionsKt.m123306I0(listM72622b));
    }

    @Override // ec3.InterfaceC24583d
    @NotNull
    /* renamed from: b, reason: from getter */
    public EnumC7844b getSelectionMode() {
        return this.selectionMode;
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: c */
    public void mo72601c() {
        Selection selection = getSelection();
        m72617u(m72611o().m72621a(C41063f.m123527n(), false));
        this.onSelectionChanged.invoke(selection, m72611o());
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: d */
    public boolean mo72602d(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return m72611o().m72622b().contains(date);
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: e */
    public void mo72603e(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        List<LocalDate> listMo63516k = this.selectionCalculationStrategy.mo63516k(date, getSelection(), getSelectionMode(), mo72605g(), m72613q());
        if (this.confirmSelectionChange.invoke(date, listMo63516k).booleanValue()) {
            Selection selection = getSelection();
            m72615s(m72612p(listMo63516k));
            m72617u(m72611o().m72621a(listMo63516k, m72609m()));
            this.onSelectionChanged.invoke(selection, getSelection());
        }
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: f */
    public void mo72604f(boolean isSelected) {
        m72616t(isSelected);
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: g */
    public boolean mo72605g() {
        return m72608l();
    }

    @Override // ec3.InterfaceC24583d
    @NotNull
    public Selection getSelection() {
        return m72611o();
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: h */
    public boolean mo72606h() {
        return m72609m();
    }

    @Override // ec3.InterfaceC24583d
    /* renamed from: i */
    public void mo72607i(boolean isSelected) {
        m72614r(isSelected);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final boolean m72608l() {
        return ((Boolean) this._isEndSelected.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final boolean m72609m() {
        return ((Boolean) this._isSameDateAsStartAndEndSelected.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final boolean m72610n() {
        return ((Boolean) this._isStartSelected.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final Selection m72611o() {
        return (Selection) this._selection.getValue();
    }

    /* renamed from: p */
    public final boolean m72612p(List<LocalDate> newSelectionDates) {
        return getSelectionMode() == EnumC7844b.f40264f && this.isStartEndRangeSameDateEnabled && !m72611o().getStartEndRangeSameDate() && newSelectionDates.size() == 1 && m72611o().m72622b().size() == 1 && Intrinsics.m123810e(CollectionsKt.m123361v0(newSelectionDates), CollectionsKt.m123361v0(m72611o().m72622b()));
    }

    /* renamed from: q */
    public boolean m72613q() {
        return m72610n();
    }

    /* renamed from: r */
    public final void m72614r(boolean z14) {
        this._isEndSelected.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public final void m72615s(boolean z14) {
        this._isSameDateAsStartAndEndSelected.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public final void m72616t(boolean z14) {
        this._isStartSelected.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public final void m72617u(Selection selection) {
        this._selection.setValue(selection);
    }
}
