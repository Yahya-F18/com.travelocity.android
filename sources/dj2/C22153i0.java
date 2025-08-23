package dj2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DestinationInput;
import p408lh.PropertyLodgingCardQuery;
import p447nh.PhotosSocialInteractionElement;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PhotosQuickPreview.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÕ\u0002\u0010.\u001a\u00020%2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00022\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00022\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00022\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\u00182\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020'2\u0006\u0010+\u001a\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020%0,H\u0007¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/w23;", "criteria", "", "Lmd0/y63;", ShareLogConstants.ROOMS, "Lmd0/k03;", "dateRange", "Lmd0/af0;", "destination", "Lmd0/h33;", "propertyShopOptions", "Lmd0/i33;", Constants.HOTEL_FILTER_SORT_KEY, "Lmd0/x23;", "filters", "Lmd0/q13;", "marketing", "Lmd0/fm2;", "searchPagination", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "", "returnPropertyType", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Lnh/g;", "photosSocialInteractionElement", "Lkotlin/Function0;", "onClose", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lmd0/af0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lnh/g;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;IIII)V", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj2.i0 */
/* loaded from: classes2.dex */
public final class C22153i0 {

    /* compiled from: QueryComponents_PhotosQuickPreview.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.QueryComponents_PhotosQuickPreviewKt$PhotosQuickPreview$1$1", m123675f = "QueryComponents_PhotosQuickPreview.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dj2.i0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76532d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyLodgingCardQuery.Data> f76533e;

        /* renamed from: f */
        public final /* synthetic */ PropertyLodgingCardQuery f76534f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f76535g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f76536h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f76537i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyLodgingCardQuery.Data> interfaceC0087n, PropertyLodgingCardQuery propertyLodgingCardQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f76533e = interfaceC0087n;
            this.f76534f = propertyLodgingCardQuery;
            this.f76535g = enumC81214a;
            this.f76536h = enumC76865f;
            this.f76537i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f76533e, this.f76534f, this.f76535g, this.f76536h, this.f76537i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76532d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f76533e.mo242w(this.f76534f, this.f76535g, this.f76536h, false, this.f76537i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PhotosQuickPreview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dj2.i0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyLodgingCardQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyLodgingCardQuery.Data>> f76538d;

        /* renamed from: e */
        public final /* synthetic */ PhotosSocialInteractionElement f76539e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f76540f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<PropertyLodgingCardQuery.Data>> interfaceC53426d3, PhotosSocialInteractionElement photosSocialInteractionElement, Function0<Unit> function0) {
            this.f76538d = interfaceC53426d3;
            this.f76539e = photosSocialInteractionElement;
            this.f76540f = function0;
        }

        /* renamed from: a */
        public final void m64867a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<PropertyLodgingCardQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1397716477, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.PhotosQuickPreview.<anonymous> (QueryComponents_PhotosQuickPreview.kt:113)");
            }
            C22176o.m64899h(this.f76538d, this.f76539e, this.f76540f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyLodgingCardQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m64867a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:403:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64865b(md0.ContextInput r32, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r33, ma.AbstractC46506w0<? extends java.util.List<md0.RoomInput>> r34, ma.AbstractC46506w0<md0.PropertyDateRangeInput> r35, @org.jetbrains.annotations.NotNull final md0.DestinationInput r36, ma.AbstractC46506w0<md0.PropertyShopOptionsInput> r37, ma.AbstractC46506w0<? extends md0.i33> r38, ma.AbstractC46506w0<md0.PropertySearchFiltersInput> r39, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r40, ma.AbstractC46506w0<md0.PaginationInput> r41, ma.AbstractC46506w0<md0.ShoppingContextInput> r42, ma.AbstractC46506w0<java.lang.Boolean> r43, ma.AbstractC46506w0<md0.ProductShoppingCriteriaInput> r44, wz2.EnumC81214a r45, uz2.EnumC76865f r46, vz2.AbstractC78634e r47, boolean r48, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r49, java.lang.String r50, java.lang.String r51, @org.jetbrains.annotations.NotNull final p447nh.PhotosSocialInteractionElement r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dj2.C22153i0.m64865b(md0.u40, ma.w0, ma.w0, ma.w0, md0.af0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, nh.g, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m64866c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, PhotosSocialInteractionElement photosSocialInteractionElement, Function0 function0, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m64865b(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, destinationInput, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, abstractC46506w08, abstractC46506w09, abstractC46506w010, abstractC46506w011, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, photosSocialInteractionElement, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
