package zh2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mk.LodgingProductCardQuery;
import p497oy.LodgingCard;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingProductCardContainer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a³\u0001\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000728\b\u0002\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\f0\u000e2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lmk/a$c;", "result", "", "propertyId", "Lkotlin/Function1;", "Lzh2/h;", "Lkotlin/ParameterName;", "name", "data", "", "launchExternalComponent", "Lkotlin/Function2;", "responsePropertyId", "Lmk/a$i;", "propertyInfo", "onSuccess", "Lzh2/i;", "interaction", "lodgingProductCardInteractions", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Luz2/d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zh2.g */
/* loaded from: classes19.dex */
public final class C87368g {

    /* compiled from: LodgingProductCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodgingProductCard.LodgingProductCardContainerKt$LodgingProductSummaryContainer$4$1", m123675f = "LodgingProductCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zh2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361709d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<LodgingProductCardQuery.Data> f361710e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC76863d<LodgingProductCardQuery.Data> abstractC76863d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f361710e = abstractC76863d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f361710e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361709d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingProductCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodgingProductCard.LodgingProductCardContainerKt$LodgingProductSummaryContainer$6$1", m123675f = "LodgingProductCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zh2.g$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361711d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<LodgingProductCardQuery.Data> f361712e;

        /* renamed from: f */
        public final /* synthetic */ String f361713f;

        /* renamed from: g */
        public final /* synthetic */ Function2<String, LodgingProductCardQuery.PropertyInfo, Unit> f361714g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<LodgingProductCardQuery.Data> abstractC76863d, String str, Function2<? super String, ? super LodgingProductCardQuery.PropertyInfo, Unit> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f361712e = abstractC76863d;
            this.f361713f = str;
            this.f361714g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f361712e, this.f361713f, this.f361714g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LodgingProductCardQuery.Card card;
            LodgingCard lodgingCard;
            String id4;
            C23268a.m68194g();
            if (this.f361711d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LodgingProductCardQuery.PropertyInfo propertyInfo = ((LodgingProductCardQuery.Data) ((AbstractC76863d.Success) this.f361712e).mo240752a()).getPropertyInfo();
            String str = this.f361713f;
            Function2<String, LodgingProductCardQuery.PropertyInfo, Unit> function2 = this.f361714g;
            LodgingProductCardQuery.OnLodgingProductViewSuccess onLodgingProductViewSuccess = propertyInfo.getLodgingProduct().getOnLodgingProductViewSuccess();
            if (onLodgingProductViewSuccess != null && (card = onLodgingProductViewSuccess.getCard()) != null && (lodgingCard = card.getLodgingCard()) != null && (id4 = lodgingCard.getId()) != null) {
                str = id4;
            }
            function2.invoke(str, propertyInfo);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0151  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274410f(androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<mk.LodgingProductCardQuery.Data> r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, kotlin.jvm.functions.Function1<? super zh2.AbstractC87369h, kotlin.Unit> r28, kotlin.jvm.functions.Function2<? super java.lang.String, ? super mk.LodgingProductCardQuery.PropertyInfo, kotlin.Unit> r29, kotlin.jvm.functions.Function1<? super zh2.AbstractC87370i, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zh2.C87368g.m274410f(androidx.compose.ui.Modifier, uz2.d, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m274411g(AbstractC87369h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m274412h(Modifier modifier, AbstractC76863d abstractC76863d, String str, Function1 function1, Function2 function2, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274410f(modifier, abstractC76863d, str, function1, function2, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m274413i(String str, LodgingProductCardQuery.PropertyInfo propertyInfo) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(propertyInfo, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m274414j(AbstractC87370i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m274415k() {
        return Unit.f159932a;
    }
}
