package sy2;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.virtualAgent.C9484R;
import du3.C23268a;
import ix2.AbstractC35723f;
import ix2.AbstractC35730m;
import ix2.ClientSideAttributes;
import ix2.Errors;
import ix2.InterfaceC35731n;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p659v1.C77022g;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import si2.C68779c;
import si2.EnumC68777a;
import vx2.BannerData;
import vx2.C78532p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: VacBanner.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u001aE\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\"\u0017\u0010\u001a\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"", "visibility", "Lkotlin/Function0;", "", "forceConnectWebSocket", "Lvx2/c;", "bannerData", "Lsi2/c;", "connectivityManager", "Landroidx/compose/ui/Modifier;", "modifier", "d", "(ZLkotlin/jvm/functions/Function0;Lvx2/c;Lsi2/c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lix2/n;", "tracker", "", "Lix2/c;", "error", "h", "(Lix2/n;Ljava/util/List;)V", "i", "(Lvx2/c;Landroidx/compose/runtime/a;I)Lvx2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvx2/c;", "getDefaultBannerData", "()Lvx2/c;", "defaultBannerData", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sy2.d */
/* loaded from: classes2.dex */
public final class C71225d {

    /* renamed from: a */
    @NotNull
    public static final BannerData f285379a;

    /* compiled from: VacBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.errorview.VacBannerKt$VacBanner$1$1", m123675f = "VacBanner.kt", m123676l = {59}, m123677m = "invokeSuspend")
    /* renamed from: sy2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f285380d;

        /* renamed from: e */
        public final /* synthetic */ C68779c f285381e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f285382f;

        /* compiled from: VacBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sy2.d$a$a, reason: collision with other inner class name */
        public static final class C90148a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f285383d;

            /* compiled from: VacBanner.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: sy2.d$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90149a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f285384a;

                static {
                    int[] iArr = new int[EnumC68777a.values().length];
                    try {
                        iArr[EnumC68777a.f275664d.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f285384a = iArr;
                }
            }

            public C90148a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f285383d = interfaceC53449i1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(EnumC68777a enumC68777a, Continuation<? super Unit> continuation) {
                if (C90149a.f285384a[enumC68777a.ordinal()] == 1) {
                    this.f285383d.setValue(Boxing.m123669a(false));
                } else {
                    this.f285383d.setValue(Boxing.m123669a(true));
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C68779c c68779c, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f285381e = c68779c;
            this.f285382f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f285381e, this.f285382f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f285380d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EnumC68777a> interfaceC5604iM214977f = this.f285381e.m214977f();
                C90148a c90148a = new C90148a(this.f285382f);
                this.f285380d = 1;
                if (interfaceC5604iM214977f.collect(c90148a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.errorview.VacBannerKt$VacBanner$3$1", m123675f = "VacBanner.kt", m123676l = {115}, m123677m = "invokeSuspend")
    /* renamed from: sy2.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f285385d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f285386e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3143y c3143y, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f285386e = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f285386e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f285385d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f285385d = 1;
                if (C84143y0.m264760b(300L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f285386e.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    static {
        C78532p0 c78532p0 = C78532p0.f321752a;
        f285379a = new BannerData(c78532p0.m246590o(), c78532p0.m246576a(), c78532p0.m246584i(), c78532p0.m246600y());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0161  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m222844d(boolean r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, vx2.BannerData r33, si2.C68779c r34, androidx.compose.p019ui.Modifier r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 891
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sy2.C71225d.m222844d(boolean, kotlin.jvm.functions.Function0, vx2.c, si2.c, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m222845e(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, -8.0f);
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241424a());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m222846f(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, -8.0f);
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241424a());
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m222847g(boolean z14, Function0 function0, BannerData bannerData, C68779c c68779c, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m222844d(z14, function0, bannerData, c68779c, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m222848h(@NotNull InterfaceC35731n tracker, @NotNull List<Errors> error) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(error, "error");
        AbstractC35723f.ErrorList errorList = new AbstractC35723f.ErrorList(error);
        InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, AbstractC35730m.h.f136804b.getEventName(), C41076s.m123584f(TuplesKt.m122991a(errorList.getRawValue(), errorList)), null, 9, null), null, null, null, 28, null);
    }

    /* renamed from: i */
    public static final BannerData m222849i(BannerData bannerData, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-575944977);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-575944977, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.errorview.withDefaultBannerData (VacBanner.kt:144)");
        }
        String strM223057b = C71330i.m223057b(C9484R.string.banner_title, interfaceC3048a, 0);
        String strM223057b2 = C71330i.m223057b(C9484R.string.banner_description, interfaceC3048a, 0);
        String strM223057b3 = C71330i.m223057b(C9484R.string.lost_connection, interfaceC3048a, 0);
        String strM223057b4 = C71330i.m223057b(C9484R.string.try_to_reconnect, interfaceC3048a, 0);
        interfaceC3048a.mo12271u(-684788947);
        boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(bannerData)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            String string = StringsKt.m130352t1(bannerData.getSeemOffline()).toString();
            if (string.length() != 0) {
                strM223057b = string;
            }
            String string2 = StringsKt.m130352t1(bannerData.getCheckConnection()).toString();
            if (string2.length() != 0) {
                strM223057b2 = string2;
            }
            String string3 = StringsKt.m130352t1(bannerData.getLostConnection()).toString();
            if (string3.length() != 0) {
                strM223057b3 = string3;
            }
            String string4 = StringsKt.m130352t1(bannerData.getTryToReconnect()).toString();
            if (string4.length() != 0) {
                strM223057b4 = string4;
            }
            objMo12199O = bannerData.m246452a(strM223057b, strM223057b2, strM223057b3, strM223057b4);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        BannerData bannerData2 = (BannerData) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return bannerData2;
    }
}
