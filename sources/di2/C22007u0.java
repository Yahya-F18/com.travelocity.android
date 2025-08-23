package di2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
import ig2.AbstractC34493x6;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import p556qy.AndroidPropertyOffersPropertyInfoQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_LodgingContainerRoomDetailsContainer.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aó\u0002\u0010,\u001a\u00020!2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0006\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00122\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f2\b\b\u0002\u0010#\u001a\u00020\u00072\b\b\u0002\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010\u00072\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020!0\u001f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020!0*H\u0007¢\u0006\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/q13;", "marketing", "Lmd0/jx2;", "productIdentifier", "", "propertyId", "referrer", "Lmd0/w23;", "searchCriteria", "Lmd0/t83;", "searchOffer", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/m33;", "travelAdTrackingInfo", "", "includeCategorizedListings", "includeLodgingOffersPriceDetails", "includeFallback", "includeUnits", "includeAllOffersInclude", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "currentRoomTypeId", "isTabletMode", "buttonLabel", "Lig2/x6;", "reserveButtonHandler", "Lkotlin/Function0;", "reserveDismissDialog", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;ZZLma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;IIII)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di2.u0 */
/* loaded from: classes19.dex */
public final class C22007u0 {

    /* compiled from: QueryComponents_LodgingContainerRoomDetailsContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodgingProductCard.summary.QueryComponents_LodgingContainerRoomDetailsContainerKt$LodgingContainerRoomDetailsContainer$1$1", m123675f = "QueryComponents_LodgingContainerRoomDetailsContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: di2.u0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76094d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<AndroidPropertyOffersPropertyInfoQuery.Data> f76095e;

        /* renamed from: f */
        public final /* synthetic */ AndroidPropertyOffersPropertyInfoQuery f76096f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f76097g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f76098h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f76099i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<AndroidPropertyOffersPropertyInfoQuery.Data> interfaceC0087n, AndroidPropertyOffersPropertyInfoQuery androidPropertyOffersPropertyInfoQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f76095e = interfaceC0087n;
            this.f76096f = androidPropertyOffersPropertyInfoQuery;
            this.f76097g = enumC81214a;
            this.f76098h = enumC76865f;
            this.f76099i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f76095e, this.f76096f, this.f76097g, this.f76098h, this.f76099i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76094d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f76095e.mo242w(this.f76096f, this.f76097g, this.f76098h, false, this.f76099i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_LodgingContainerRoomDetailsContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di2.u0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidPropertyOffersPropertyInfoQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data> f76100d;

        /* renamed from: e */
        public final /* synthetic */ String f76101e;

        /* renamed from: f */
        public final /* synthetic */ String f76102f;

        /* renamed from: g */
        public final /* synthetic */ boolean f76103g;

        /* renamed from: h */
        public final /* synthetic */ String f76104h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f76105i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f76106j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data> abstractC76863d, String str, String str2, boolean z14, String str3, Function1<? super AbstractC34493x6, Unit> function1, Function0<Unit> function0) {
            this.f76100d = abstractC76863d;
            this.f76101e = str;
            this.f76102f = str2;
            this.f76103g = z14;
            this.f76104h = str3;
            this.f76105i = function1;
            this.f76106j = function0;
        }

        /* renamed from: a */
        public final void m64591a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(476485975, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.LodgingContainerRoomDetailsContainer.<anonymous> (QueryComponents_LodgingContainerRoomDetailsContainer.kt:111)");
            }
            C21969b0.m64493g(this.f76100d, this.f76101e, this.f76102f, this.f76103g, this.f76104h, this.f76105i, this.f76106j, interfaceC3048a, AbstractC76863d.f311893d, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidPropertyOffersPropertyInfoQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m64591a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:453:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64589b(md0.ContextInput r38, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r39, ma.AbstractC46506w0<md0.ProductIdentifierInput> r40, @org.jetbrains.annotations.NotNull final java.lang.String r41, ma.AbstractC46506w0<java.lang.String> r42, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r43, ma.AbstractC46506w0<md0.SearchOfferInput> r44, ma.AbstractC46506w0<md0.ShoppingContextInput> r45, ma.AbstractC46506w0<md0.PropertyTravelAdTrackingInfoInput> r46, final boolean r47, final boolean r48, ma.AbstractC46506w0<java.lang.Boolean> r49, ma.AbstractC46506w0<java.lang.Boolean> r50, ma.AbstractC46506w0<java.lang.Boolean> r51, wz2.EnumC81214a r52, uz2.EnumC76865f r53, vz2.AbstractC78634e r54, boolean r55, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r56, java.lang.String r57, java.lang.String r58, @org.jetbrains.annotations.NotNull final java.lang.String r59, final boolean r60, final java.lang.String r61, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r62, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r63, androidx.compose.runtime.InterfaceC3048a r64, final int r65, final int r66, final int r67, final int r68) {
        /*
            Method dump skipped, instructions count: 1943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C22007u0.m64589b(md0.u40, ma.w0, ma.w0, java.lang.String, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, boolean, boolean, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m64590c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, String str, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, boolean z14, boolean z15, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z16, Function3 function3, String str2, String str3, String str4, boolean z17, String str5, Function1 function1, Function0 function0, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m64589b(contextInput, abstractC46506w0, abstractC46506w02, str, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, z14, z15, abstractC46506w08, abstractC46506w09, abstractC46506w010, enumC81214a, enumC76865f, abstractC78634e, z16, function3, str2, str3, str4, z17, str5, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
