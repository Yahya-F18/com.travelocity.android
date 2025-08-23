package cm2;

import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import b22.C5886h;
import b22.InterfaceC5881c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import mo.RandomAccessOneQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: FastTrack.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a}\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aI\u0010\u001c\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00102\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lmd0/jx2;", "productIdentifier", "", "featureId", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "Lvz2/e;", "batching", "Lkotlin/Function1;", "", "", "onError", "Lwz2/a;", "cacheStrategy", "Lb22/c;", "fastTrackActionHandler", "Luz2/f;", "fetchStrategy", "Lah1/d;", "choreographyConfig", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/jx2;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd0/u40;Lvz2/e;Lkotlin/jvm/functions/Function3;Lwz2/a;Lb22/c;Luz2/f;Lah1/d;Landroidx/compose/runtime/a;II)V", "Luz2/d;", "Lmo/a$b;", "result", "actionHandler", "e", "(Luz2/d;Landroidx/compose/ui/Modifier;Lb22/c;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cm2.d */
/* loaded from: classes2.dex */
public final class C8392d {

    /* compiled from: FastTrack.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cm2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, InterfaceC5625s0<? extends AbstractC76863d<? extends RandomAccessOneQuery.Data>>> {

        /* renamed from: d */
        public final /* synthetic */ String f42870d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f42871e;

        /* renamed from: f */
        public final /* synthetic */ ProductIdentifierInput f42872f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC78634e f42873g;

        /* renamed from: h */
        public final /* synthetic */ EnumC81214a f42874h;

        /* renamed from: i */
        public final /* synthetic */ EnumC76865f f42875i;

        public a(String str, ContextInput contextInput, ProductIdentifierInput productIdentifierInput, AbstractC78634e abstractC78634e, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f42870d = str;
            this.f42871e = contextInput;
            this.f42872f = productIdentifierInput;
            this.f42873g = abstractC78634e;
            this.f42874h = enumC81214a;
            this.f42875i = enumC76865f;
        }

        /* renamed from: a */
        public final InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> m34294a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(181745513);
            if (C3049b.m12463J()) {
                C3049b.m12472S(181745513, i14, -1, "com.eg.shareduicomponents.product.fasttrack.FastTrack.<anonymous> (FastTrack.kt:36)");
            }
            InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC5625s0M26543g = C5886h.m26543g(this.f42870d, this.f42871e, this.f42872f, this.f42873g, false, this.f42874h, this.f42875i, interfaceC3048a, AbstractC78634e.f322198a << 9, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC5625s0M26543g;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC5625s0<? extends AbstractC76863d<? extends RandomAccessOneQuery.Data>> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m34294a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: FastTrack.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cm2.d$b */
    public static final class b implements Function3<AbstractC76863d<? extends RandomAccessOneQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f42876d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5881c f42877e;

        /* renamed from: f */
        public final /* synthetic */ Function3<Throwable, InterfaceC3048a, Integer, Unit> f42878f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, InterfaceC5881c interfaceC5881c, Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f42876d = modifier;
            this.f42877e = interfaceC5881c;
            this.f42878f = function3;
        }

        /* renamed from: a */
        public final void m34295a(AbstractC76863d<RandomAccessOneQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1394974573, i14, -1, "com.eg.shareduicomponents.product.fasttrack.FastTrack.<anonymous> (FastTrack.kt:47)");
            }
            C8392d.m34291e(result, this.f42876d, this.f42877e, this.f42878f, interfaceC3048a, AbstractC76863d.f311893d | (i14 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends RandomAccessOneQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m34295a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0104  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34289c(@org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r21, @org.jetbrains.annotations.NotNull final java.lang.String r22, androidx.compose.p019ui.Modifier r23, md0.ContextInput r24, vz2.AbstractC78634e r25, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, wz2.EnumC81214a r27, b22.InterfaceC5881c r28, uz2.EnumC76865f r29, ah1.ChoreographyConfig r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cm2.C8392d.m34289c(md0.jx2, java.lang.String, androidx.compose.ui.Modifier, md0.u40, vz2.e, kotlin.jvm.functions.Function3, wz2.a, b22.c, uz2.f, ah1.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m34290d(ProductIdentifierInput productIdentifierInput, String str, Modifier modifier, ContextInput contextInput, AbstractC78634e abstractC78634e, Function3 function3, EnumC81214a enumC81214a, InterfaceC5881c interfaceC5881c, EnumC76865f enumC76865f, ChoreographyConfig choreographyConfig, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34289c(productIdentifierInput, str, modifier, contextInput, abstractC78634e, function3, enumC81214a, interfaceC5881c, enumC76865f, choreographyConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34291e(final uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data> r17, androidx.compose.p019ui.Modifier r18, b22.InterfaceC5881c r19, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cm2.C8392d.m34291e(uz2.d, androidx.compose.ui.Modifier, b22.c, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m34292f(AbstractC76863d abstractC76863d, Modifier modifier, InterfaceC5881c interfaceC5881c, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34291e(abstractC76863d, modifier, interfaceC5881c, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
