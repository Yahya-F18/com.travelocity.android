package en2;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import bn2.ReviewsListData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f00.ProductReviews;
import fn2.AbstractC27658a;
import fn2.C27659b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.ContextInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43179n0;
import p401l7.C43171j0;
import p401l7.C43173k0;
import p401l7.C43175l0;
import uz2.InterfaceC76873n;
import vz2.AbstractC78634e;
import zv3.EnumC88742a;

/* compiled from: ProductReviewsListUseCase.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010+R\u001f\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0-8\u0006¢\u0006\f\n\u0004\b\u001c\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\n0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010+R \u00106\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010.\u001a\u0004\b5\u00100R\u001c\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u000108078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010B\u001a\u0004\u0018\u00010\u000f8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b/\u0010C\u001a\u0004\b=\u0010D¨\u0006E"}, m122960d2 = {"Len2/g;", "", "Lmd0/u40;", "contextInput", "Lvz2/e;", "batching", "Luz2/n;", "sharedUIRepo", "<init>", "(Lmd0/u40;Lvz2/e;Luz2/n;)V", "Lfn2/a;", "state", "", "p", "(Lfn2/a;)V", "Lmd0/jx2;", "productIdentifierInput", "o", "(Lmd0/jx2;)V", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "m", "(I)Lmd0/jx2;", "n", "()V", "Law3/i;", "Ll7/l0;", "Lf00/f0$a;", "e", "()Law3/i;", "", "Lmd0/vf2;", "numberValueInput", "d", "(Ljava/util/List;Lmd0/vf2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "Lvz2/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luz2/n;", "Law3/e0;", "Lbn2/a;", "Law3/e0;", "_reviewsDataState", "Law3/s0;", "Law3/s0;", "j", "()Law3/s0;", "reviewsDataState", PhoneLaunchActivity.TAG, "_reviewsListState", "g", "k", "reviewsListState", "Law3/d0;", "", "h", "Law3/d0;", "_sendLoadMoreEvent", "Law3/i0;", "i", "Law3/i0;", "l", "()Law3/i0;", "sendLoadMoreEvent", "value", "Lmd0/jx2;", "()Lmd0/jx2;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en2.g */
/* loaded from: classes2.dex */
public final class C25282g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC78634e batching;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ReviewsListData> _reviewsDataState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ReviewsListData> reviewsDataState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC27658a> _reviewsListState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC27658a> reviewsListState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> _sendLoadMoreEvent;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> sendLoadMoreEvent;

    /* renamed from: j, reason: from kotlin metadata */
    public ProductIdentifierInput productIdentifierInput;

    /* compiled from: ProductReviewsListUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en2.g$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Integer, ProductIdentifierInput> {
        public a(Object obj) {
            super(1, obj, C25282g.class, "getUpdatedProductIdentifierInput", "getUpdatedProductIdentifierInput(I)Lcom/bex/graphqlmodels/type/ProductIdentifierInput;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ProductIdentifierInput invoke(Integer num) {
            return m75028r(num.intValue());
        }

        /* renamed from: r */
        public final ProductIdentifierInput m75028r(int i14) {
            return ((C25282g) this.receiver).m75024m(i14);
        }
    }

    /* compiled from: ProductReviewsListUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en2.g$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        public b(Object obj) {
            super(0, obj, C25282g.class, "onLoadMore", "onLoadMore$product_productionRelease()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C25282g) this.receiver).m75025n();
        }
    }

    public C25282g(@NotNull ContextInput contextInput, @NotNull AbstractC78634e batching, @NotNull InterfaceC76873n sharedUIRepo) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(batching, "batching");
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        this.contextInput = contextInput;
        this.batching = batching;
        this.sharedUIRepo = sharedUIRepo;
        InterfaceC5597e0<ReviewsListData> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._reviewsDataState = interfaceC5597e0M25784a;
        this.reviewsDataState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<AbstractC27658a> interfaceC5597e0M25784a2 = C5629u0.m25784a(AbstractC27658a.b.f101949a);
        this._reviewsListState = interfaceC5597e0M25784a2;
        this.reviewsListState = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, EnumC88742a.f367005e, 2, null);
        this._sendLoadMoreEvent = interfaceC5595d0M25715b;
        this.sendLoadMoreEvent = C5608k.m25676a(interfaceC5595d0M25715b);
    }

    /* renamed from: f */
    public static final Unit m75015f(C25282g c25282g, ReviewsListData reviewsListData) {
        c25282g._reviewsDataState.setValue(reviewsListData);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m75016g(C25282g c25282g, AbstractC27658a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c25282g._reviewsListState.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m75018d(List<NumberValueInput> list, NumberValueInput numberValueInput) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((NumberValueInput) next).getId(), numberValueInput.getId())) {
                    break;
                }
            }
        }
        NumberValueInput numberValueInput2 = (NumberValueInput) next;
        if (numberValueInput2 != null) {
            list.remove(numberValueInput2);
        }
        list.add(numberValueInput);
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC5604i<C43175l0<ProductReviews.Detail>> m75019e() {
        ContextInput contextInput = this.contextInput;
        InterfaceC76873n interfaceC76873n = this.sharedUIRepo;
        AbstractC78634e abstractC78634e = this.batching;
        final C27659b c27659b = new C27659b(new a(this), contextInput, abstractC78634e, interfaceC76873n, new Function1() { // from class: en2.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25282g.m75015f(this.f91130d, (ReviewsListData) obj);
            }
        }, new Function1() { // from class: en2.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25282g.m75016g(this.f91131d, (AbstractC27658a) obj);
            }
        }, new b(this));
        return new C43171j0(new C43173k0(10, 3, false, 0, 0, 0, 60, null), null, new Function0() { // from class: en2.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C25282g.m75017h(c27659b);
            }
        }, 2, null).m136234a();
    }

    /* renamed from: i, reason: from getter */
    public final ProductIdentifierInput getProductIdentifierInput() {
        return this.productIdentifierInput;
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC5625s0<ReviewsListData> m75021j() {
        return this.reviewsDataState;
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC5625s0<AbstractC27658a> m75022k() {
        return this.reviewsListState;
    }

    @NotNull
    /* renamed from: l */
    public final InterfaceC5605i0<String> m75023l() {
        return this.sendLoadMoreEvent;
    }

    /* renamed from: m */
    public final ProductIdentifierInput m75024m(int page) {
        PropertySearchCriteriaInput propertySearchCriteriaInputM161534b;
        List<NumberValueInput> arrayList;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M150481f;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e;
        List<NumberValueInput> listM146515a;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c;
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
        AbstractC46506w0<TravelSearchCriteriaInput> abstractC46506w0M152396g;
        TravelSearchCriteriaInput travelSearchCriteriaInputM146515a;
        AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0M153959f;
        ProductIdentifierInput productIdentifierInput = this.productIdentifierInput;
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = (productIdentifierInput == null || (abstractC46506w0M152396g = productIdentifierInput.m152396g()) == null || (travelSearchCriteriaInputM146515a = abstractC46506w0M152396g.m146515a()) == null || (abstractC46506w0M153959f = travelSearchCriteriaInputM146515a.m153959f()) == null) ? null : abstractC46506w0M153959f.m146515a();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = (propertySearchCriteriaInputM146515a == null || (abstractC46506w0M161537d = propertySearchCriteriaInputM146515a.m161537d()) == null) ? null : abstractC46506w0M161537d.m146515a();
        if (propertySearchCriteriaInputM146515a != null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c((shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150478c = shoppingSearchCriteriaInputM146515a.m150478c()) == null) ? null : abstractC46506w0M150478c.m146515a());
            AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d = shoppingSearchCriteriaInputM146515a != null ? shoppingSearchCriteriaInputM146515a.m150479d() : null;
            if (abstractC46506w0M150479d == null || (listM146515a = abstractC46506w0M150479d.m146515a()) == null || (arrayList = CollectionsKt.m123358t1(listM146515a)) == null) {
                arrayList = new ArrayList<>();
            }
            m75018d(arrayList, new NumberValueInput("size", 10));
            m75018d(arrayList, new NumberValueInput("pageIndex", page));
            propertySearchCriteriaInputM161534b = PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInputM146515a, null, companion.m146519c(new ShoppingSearchCriteriaInput(abstractC46506w0M146519c, companion.m146518b(arrayList), companion.m146519c((shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150480e = shoppingSearchCriteriaInputM146515a.m150480e()) == null) ? null : abstractC46506w0M150480e.m146515a()), companion.m146519c((shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150481f = shoppingSearchCriteriaInputM146515a.m150481f()) == null) ? null : abstractC46506w0M150481f.m146515a()), companion.m146519c((shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) == null) ? null : abstractC46506w0M150482g.m146515a()))), 1, null);
        } else {
            propertySearchCriteriaInputM161534b = null;
        }
        ProductIdentifierInput productIdentifierInput2 = this.productIdentifierInput;
        if (productIdentifierInput2 == null) {
            return null;
        }
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        return ProductIdentifierInput.m152390b(productIdentifierInput2, null, null, null, null, companion2.m146518b(new TravelSearchCriteriaInput(null, null, null, companion2.m146518b(propertySearchCriteriaInputM161534b), 7, null)), null, 47, null);
    }

    /* renamed from: n */
    public final void m75025n() {
        ProductReviews.Pagination pagination;
        InterfaceC5595d0<String> interfaceC5595d0 = this._sendLoadMoreEvent;
        ReviewsListData value = this._reviewsDataState.getValue();
        interfaceC5595d0.mo25601h((value == null || (pagination = value.getPagination()) == null) ? null : pagination.getAnalytics());
    }

    /* renamed from: o */
    public final void m75026o(@NotNull ProductIdentifierInput productIdentifierInput) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        this.productIdentifierInput = productIdentifierInput;
    }

    /* renamed from: p */
    public final void m75027p(@NotNull AbstractC27658a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._reviewsListState.setValue(state);
    }

    /* renamed from: h */
    public static final AbstractC43179n0 m75017h(C27659b c27659b) {
        return c27659b;
    }
}
