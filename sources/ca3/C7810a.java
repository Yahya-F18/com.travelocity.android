package ca3;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import jb3.C36378g;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71326e;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import wc3.AbstractC79166b;

/* compiled from: EGDSBadge.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\f\u0010\u000b\u001a.\u0010\u0013\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0018\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a<\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0003ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m122960d2 = {"Lvb3/d;", "type", "Landroidx/compose/ui/Modifier;", "modifier", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lwc3/b;", "graphicResource", "contentDesc", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvb3/d;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lwc3/b;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "b", "Ll2/v;", "labelLineHeight", "Ll2/h;", "iconSizing", "Ll2/d;", "density", "h", "(Landroidx/compose/ui/Modifier;JFLl2/d;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/layout/o1;", "Lvb3/b;", "badgeSize", "d", "(Landroidx/compose/foundation/layout/o1;Lvb3/d;Ljava/lang/String;Lvb3/b;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "badgeType", "i", "(Lvb3/d;)Lvb3/b;", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_ICON_COLOR, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lwc3/b;Lvb3/d;JLjava/lang/String;Landroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ca3.a */
/* loaded from: classes7.dex */
public final class C7810a {

    /* compiled from: EGDSBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC77610d f40011d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f40012e;

        /* renamed from: f */
        public final /* synthetic */ String f40013f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC79166b f40014g;

        /* renamed from: h */
        public final /* synthetic */ String f40015h;

        /* renamed from: i */
        public final /* synthetic */ int f40016i;

        /* renamed from: j */
        public final /* synthetic */ int f40017j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC77610d abstractC77610d, Modifier modifier, String str, AbstractC79166b abstractC79166b, String str2, int i14, int i15) {
            super(2);
            this.f40011d = abstractC77610d;
            this.f40012e = modifier;
            this.f40013f = str;
            this.f40014g = abstractC79166b;
            this.f40015h = str2;
            this.f40016i = i14;
            this.f40017j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7810a.m32195a(this.f40011d, this.f40012e, this.f40013f, this.f40014g, this.f40015h, interfaceC3048a, C53512x1.m167679a(this.f40016i | 1), this.f40017j);
        }
    }

    /* compiled from: EGDSBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ca3.a$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final b f40018d = new b();

        public b() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC77610d f40019d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f40020e;

        /* renamed from: f */
        public final /* synthetic */ String f40021f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC79166b f40022g;

        /* renamed from: h */
        public final /* synthetic */ String f40023h;

        /* renamed from: i */
        public final /* synthetic */ int f40024i;

        /* renamed from: j */
        public final /* synthetic */ int f40025j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC77610d abstractC77610d, Modifier modifier, String str, AbstractC79166b abstractC79166b, String str2, int i14, int i15) {
            super(2);
            this.f40019d = abstractC77610d;
            this.f40020e = modifier;
            this.f40021f = str;
            this.f40022g = abstractC79166b;
            this.f40023h = str2;
            this.f40024i = i14;
            this.f40025j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7810a.m32196b(this.f40019d, this.f40020e, this.f40021f, this.f40022g, this.f40023h, interfaceC3048a, C53512x1.m167679a(this.f40024i | 1), this.f40025j);
        }
    }

    /* compiled from: EGDSBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f40026d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC79166b f40027e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC77610d f40028f;

        /* renamed from: g */
        public final /* synthetic */ long f40029g;

        /* renamed from: h */
        public final /* synthetic */ String f40030h;

        /* renamed from: i */
        public final /* synthetic */ int f40031i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Modifier modifier, AbstractC79166b abstractC79166b, AbstractC77610d abstractC77610d, long j14, String str, int i14) {
            super(2);
            this.f40026d = modifier;
            this.f40027e = abstractC79166b;
            this.f40028f = abstractC77610d;
            this.f40029g = j14;
            this.f40030h = str;
            this.f40031i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7810a.m32197c(this.f40026d, this.f40027e, this.f40028f, this.f40029g, this.f40030h, interfaceC3048a, C53512x1.m167679a(this.f40031i | 1));
        }
    }

    /* compiled from: EGDSBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ca3.a$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f40032d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(1);
            this.f40032d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f40032d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.a$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2035o1 f40033d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC77610d f40034e;

        /* renamed from: f */
        public final /* synthetic */ String f40035f;

        /* renamed from: g */
        public final /* synthetic */ EnumC77608b f40036g;

        /* renamed from: h */
        public final /* synthetic */ String f40037h;

        /* renamed from: i */
        public final /* synthetic */ int f40038i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC2035o1 interfaceC2035o1, AbstractC77610d abstractC77610d, String str, EnumC77608b enumC77608b, String str2, int i14) {
            super(2);
            this.f40033d = interfaceC2035o1;
            this.f40034e = abstractC77610d;
            this.f40035f = str;
            this.f40036g = enumC77608b;
            this.f40037h = str2;
            this.f40038i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7810a.m32198d(this.f40033d, this.f40034e, this.f40035f, this.f40036g, this.f40037h, interfaceC3048a, C53512x1.m167679a(this.f40038i | 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32195a(@org.jetbrains.annotations.NotNull vb3.AbstractC77610d r16, androidx.compose.p019ui.Modifier r17, java.lang.String r18, wc3.AbstractC79166b r19, java.lang.String r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca3.C7810a.m32195a(vb3.d, androidx.compose.ui.Modifier, java.lang.String, wc3.b, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0278  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32196b(vb3.AbstractC77610d r30, androidx.compose.p019ui.Modifier r31, java.lang.String r32, wc3.AbstractC79166b r33, java.lang.String r34, androidx.compose.runtime.InterfaceC3048a r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca3.C7810a.m32196b(vb3.d, androidx.compose.ui.Modifier, java.lang.String, wc3.b, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m32197c(Modifier modifier, AbstractC79166b abstractC79166b, AbstractC77610d abstractC77610d, long j14, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC77610d abstractC77610d2;
        long j15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-523320826);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC79166b) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            abstractC77610d2 = abstractC77610d;
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC77610d2) ? 256 : 128;
        } else {
            abstractC77610d2 = abstractC77610d;
        }
        if ((i14 & 7168) == 0) {
            j15 = j14;
            i15 |= interfaceC3048aMo12172C.mo12286z(j15) ? 2048 : 1024;
        } else {
            j15 = j14;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-523320826, i15, -1, "com.expediagroup.egds.components.core.composables.badge.IconOnlyBadge (EGDSBadge.kt:180)");
            }
            float fM178530c = C57260b.m178530c(interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM6777c = C1882e.m6777c(C3519q2.m15206a(C2043r1.m7580o(modifier, C42759h.m134762p(c18518c.m48439q(interfaceC3048aMo12172C, i16) * fM178530c)), "standardIconOnlyBadge"), abstractC77610d2.getTheme().m243474b(interfaceC3048aMo12172C, 0), C2329e.m8720d(C42759h.m134762p(c18518c.m48415n(interfaceC3048aMo12172C, i16) * fM178530c)));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6777c);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            int i17 = i15;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2801r1.m11139a(C71326e.m223049c(abstractC79166b.getResource(), interfaceC3048aMo12172C, 0), str, C2043r1.m7580o(Modifier.INSTANCE, C42759h.m134762p(c18518c.m48447r(interfaceC3048aMo12172C, i16) * fM178530c)), abstractC79166b instanceof AbstractC79166b.b ? Color.INSTANCE.m13138h() : j15, interfaceC3048aMo12172C, ((i17 >> 9) & 112) | 8, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(modifier, abstractC79166b, abstractC77610d2, j15, str, i14));
        }
    }

    /* renamed from: d */
    public static final void m32198d(InterfaceC2035o1 interfaceC2035o1, AbstractC77610d abstractC77610d, String str, EnumC77608b enumC77608b, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC77610d abstractC77610d2;
        String str3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1905086057);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2035o1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            abstractC77610d2 = abstractC77610d;
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC77610d2) ? 32 : 16;
        } else {
            abstractC77610d2 = abstractC77610d;
        }
        if ((i14 & 896) == 0) {
            str3 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        } else {
            str3 = str;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC77608b) ? 2048 : 1024;
        }
        if ((i14 & 57344) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 16384 : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1905086057, i15, -1, "com.expediagroup.egds.components.core.composables.badge.StandardBadgeText (EGDSBadge.kt:152)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(interfaceC2035o1.mo7513c(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12806i()), "standardBadgeText");
            interfaceC3048aMo12172C.mo12271u(-640822213);
            boolean z14 = (57344 & i15) == 16384;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(str2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            String str4 = str3;
            C2711a4.m10603b(str4, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), abstractC77610d2.getTheme().m243476l(interfaceC3048aMo12172C, 0), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C7835a.m32277c(enumC77608b.m243466b(interfaceC3048aMo12172C, (i15 >> 9) & 14), interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 >> 6) & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(interfaceC2035o1, abstractC77610d, str, enumC77608b, str2, i14));
        }
    }

    /* renamed from: h */
    public static final Modifier m32202h(Modifier modifier, long j14, float f14, InterfaceC42755d interfaceC42755d) {
        return C2066z0.m7644e(modifier, 0.0f, C42759h.m134762p(C36378g.m108774a(j14, interfaceC42755d) - C42759h.m134762p(f14 / 2.0f)), 1, null);
    }

    /* renamed from: i */
    public static final EnumC77608b m32203i(AbstractC77610d abstractC77610d) {
        return abstractC77610d instanceof AbstractC77610d.Standard ? ((AbstractC77610d.Standard) abstractC77610d).getSize() : abstractC77610d instanceof AbstractC77610d.Loyalty ? ((AbstractC77610d.Loyalty) abstractC77610d).getSize() : EnumC77608b.f316457k;
    }
}
