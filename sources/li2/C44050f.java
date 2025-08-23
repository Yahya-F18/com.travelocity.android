package li2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p293hj.ManagedBannerContentQuery;
import pq1.C60875j;
import s72.UISPrimePageIdentity;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: ManagedBanner.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "contentTopic", "Ls72/s;", "managedBannerPageIdentity", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lli2/b;", "actionHandler", "clientName", "", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ls72/s;Lwz2/a;Luz2/f;Lli2/b;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lhj/a$h;", "managedBannerContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lhj/a$h;Lli2/b;Ls72/s;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "managed-banners_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: li2.f */
/* loaded from: classes18.dex */
public final class C44050f {

    /* compiled from: ManagedBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.managedbanners.managedbanner.ManagedBannerKt$ManagedBanner$1$1", m123675f = "ManagedBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: li2.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f176684d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ManagedBannerContentQuery.Data> f176685e;

        /* renamed from: f */
        public final /* synthetic */ ManagedBannerContentQuery f176686f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f176687g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f176688h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ManagedBannerContentQuery.Data> interfaceC0087n, ManagedBannerContentQuery c32191a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f176685e = interfaceC0087n;
            this.f176686f = c32191a;
            this.f176687g = enumC81214a;
            this.f176688h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f176685e, this.f176686f, this.f176687g, this.f176688h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f176684d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f176685e.mo241L2(this.f176686f, this.f176687g, this.f176688h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ManagedBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: li2.f$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ManagedBannerContentQuery.Data>> f176689d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC44046b f176690e;

        /* renamed from: f */
        public final /* synthetic */ String f176691f;

        /* renamed from: g */
        public final /* synthetic */ UISPrimePageIdentity f176692g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<ManagedBannerContentQuery.Data>> interfaceC53426d3, InterfaceC44046b interfaceC44046b, String str, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f176689d = interfaceC53426d3;
            this.f176690e = interfaceC44046b;
            this.f176691f = str;
            this.f176692g = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m138467a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(15657546, i14, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.ManagedBanner.<anonymous> (ManagedBanner.kt:74)");
            }
            AbstractC76863d<ManagedBannerContentQuery.Data> value = this.f176689d.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(-1835385094);
                ManagedBannerContentQuery.ManagedBannerContent hVarM95333a = ((ManagedBannerContentQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getManagedBannerContent();
                if (hVarM95333a != null) {
                    C44050f.m138463c(this.f176691f, hVarM95333a, this.f176690e, this.f176692g, null, interfaceC3048a, UISPrimePageIdentity.f272094d << 9, 16);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(-1835062694);
                C60875j.m190242r(null, null, null, null, "skeletonLines", 0.0f, null, interfaceC3048a, 24576, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);
                interfaceC3048a.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(-1306133844);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1834957542);
                InterfaceC44046b interfaceC44046b = this.f176690e;
                if (interfaceC44046b != null) {
                    interfaceC44046b.onError(((AbstractC76863d.Error) value).getThrowable(), interfaceC3048a, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m138467a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m138463c(@org.jetbrains.annotations.NotNull java.lang.String r23, @org.jetbrains.annotations.NotNull final p293hj.ManagedBannerContentQuery.ManagedBannerContent r24, li2.InterfaceC44046b r25, final s72.UISPrimePageIdentity r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: li2.C44050f.m138463c(java.lang.String, hj.a$h, li2.b, s72.s, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m138464d(String str, ManagedBannerContentQuery.ManagedBannerContent hVar, InterfaceC44046b interfaceC44046b, UISPrimePageIdentity uISPrimePageIdentity, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138463c(str, hVar, interfaceC44046b, uISPrimePageIdentity, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8 A[PHI: r17
  0x00a8: PHI (r17v11 int) = (r17v0 int), (r17v6 int), (r17v7 int) binds: [B:59:0x00a6, B:69:0x00c3, B:68:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m138465e(androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, final s72.UISPrimePageIdentity r29, wz2.EnumC81214a r30, uz2.EnumC76865f r31, li2.InterfaceC44046b r32, java.lang.String r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: li2.C44050f.m138465e(androidx.compose.ui.Modifier, java.lang.String, s72.s, wz2.a, uz2.f, li2.b, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m138466f(Modifier modifier, String str, UISPrimePageIdentity uISPrimePageIdentity, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC44046b interfaceC44046b, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138465e(modifier, str, uISPrimePageIdentity, enumC81214a, enumC76865f, interfaceC44046b, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
