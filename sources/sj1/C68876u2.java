package sj1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment;
import p237fc.AffiliatesTravelerCollectionFragment;
import p378kc.AffiliatesPagingButton;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: HorizontalPagerWithInvisibleButtons.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\n²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\t\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lfc/d2;", "data", "Lkotlin/Function0;", "", "onDismiss", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfc/d2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "showSplashScreen", "isSheetVisible", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sj1.u2 */
/* loaded from: classes18.dex */
public final class C68876u2 {

    /* compiled from: HorizontalPagerWithInvisibleButtons.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.HorizontalPagerWithInvisibleButtonsKt$HorizontalPagerWithInvisibleButtons$1$1", m123675f = "HorizontalPagerWithInvisibleButtons.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: sj1.u2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275937d;

        /* renamed from: e */
        public final /* synthetic */ int f275938e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f275939f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f275938e = i14;
            this.f275939f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f275938e, this.f275939f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f275937d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Duration.Companion companion = Duration.INSTANCE;
                long jM130508s = DurationKt.m130508s(this.f275938e / 1000, DurationUnit.f164534h);
                this.f275937d = 1;
                if (C84143y0.m264761c(jM130508s, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C68876u2.m215237f(this.f275939f, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HorizontalPagerWithInvisibleButtons.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sj1.u2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesTravelerCollectionFragment.SplashScreenImage f275940d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails f275941e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails f275942f;

        /* renamed from: g */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader f275943g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f275944h;

        /* renamed from: i */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsSuccessResponseFragment f275945i;

        /* renamed from: j */
        public final /* synthetic */ int f275946j;

        /* renamed from: k */
        public final /* synthetic */ AffiliatesPagingButton f275947k;

        /* renamed from: l */
        public final /* synthetic */ AffiliatesPagingButton f275948l;

        /* renamed from: m */
        public final /* synthetic */ String f275949m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f275950n;

        public b(AffiliatesTravelerCollectionFragment.SplashScreenImage splashScreenImage, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader collectionHeader, Function0<Unit> function0, AffiliatesTravelerCollectionDetailsSuccessResponseFragment affiliatesTravelerCollectionDetailsSuccessResponseFragment, int i14, AffiliatesPagingButton affiliatesPagingButton, AffiliatesPagingButton affiliatesPagingButton2, String str, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f275940d = splashScreenImage;
            this.f275941e = shopDetails;
            this.f275942f = collectionDetails;
            this.f275943g = collectionHeader;
            this.f275944h = function0;
            this.f275945i = affiliatesTravelerCollectionDetailsSuccessResponseFragment;
            this.f275946j = i14;
            this.f275947k = affiliatesPagingButton;
            this.f275948l = affiliatesPagingButton2;
            this.f275949m = str;
            this.f275950n = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m215243a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1309821775, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.HorizontalPagerWithInvisibleButtons.<anonymous> (HorizontalPagerWithInvisibleButtons.kt:65)");
            }
            if (C68876u2.m215235d(this.f275950n)) {
                interfaceC3048a.mo12271u(-398751277);
                C68848n2.m215175j(this.f275940d, this.f275941e, this.f275942f, this.f275943g, this.f275944h, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-398439975);
                C68853p.m215215v(this.f275945i, this.f275946j, this.f275944h, this.f275947k, this.f275948l, this.f275949m, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m215243a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bf  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215234c(@org.jetbrains.annotations.NotNull p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sj1.C68876u2.m215234c(fc.d2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: d */
    public static final boolean m215235d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final Unit m215236e(AffiliatesTravelerCollectionDetailsSuccessResponseFragment affiliatesTravelerCollectionDetailsSuccessResponseFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215234c(affiliatesTravelerCollectionDetailsSuccessResponseFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m215237f(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g */
    public static final boolean m215238g(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final void m215239h(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: i */
    public static final Unit m215240i(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m215239h(interfaceC53449i1, !m215238g(interfaceC53449i1));
        function0.invoke();
        return Unit.f159932a;
    }
}
