package xa3;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6422c;
import bd3.AbstractC6423d;
import bd3.C6424e;
import bd3.EnumC6421b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53927c;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSScrim.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001a1\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u000f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\"\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\"\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0003ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001d\u0010\u001c\u001a9\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001f0$0#2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\b\u0001\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010(\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b(\u0010)\u001a\"\u0010*\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0003ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010-\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020,H\u0003¢\u0006\u0004\b-\u0010.\u001a\"\u00101\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020/2\u0006\u00100\u001a\u00020\u0016H\u0003ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001a2\u00107\u001a\u00020\u0002*\u00020\u00022\u0006\u00103\u001a\u00020\u00112\b\b\u0002\u00104\u001a\u00020%2\b\b\u0002\u00106\u001a\u000205H\u0002ø\u0001\u0000¢\u0006\u0004\b7\u00108\u001a=\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001f0$0#2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u00109\u001a\b\u0012\u0004\u0012\u00020%0\u001eH\u0002¢\u0006\u0004\b:\u0010;\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006=²\u0006\u000e\u0010<\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lbd3/c;", "type", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbd3/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "displayTitle", "title", "subTitle", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "d", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/b0;", "i", "(Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/b0;", "Lbd3/d;", "scrimWidth", "Ll2/r;", "size", "p", "(Lbd3/d;JLandroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/b0;", "q", "r", "(Lbd3/d;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/b0;", "s", "", "Landroidx/compose/ui/graphics/Color;", "colors", "", "stopsId", "", "Lkotlin/Pair;", "", "o", "(Ljava/util/List;ILandroidx/compose/runtime/a;I)[Lkotlin/Pair;", "l", "(Lbd3/d;Landroidx/compose/runtime/a;I)F", "n", "(Lbd3/d;JLandroidx/compose/runtime/a;I)F", "Lbd3/c$b;", "k", "(Lbd3/c$b;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/b0;", "Lbd3/c$d;", "layoutSize", "m", "(Lbd3/c$d;JLandroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/b0;", "brush", "alpha", "Landroidx/compose/ui/graphics/w;", "blendMode", "t", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/b0;FI)Landroidx/compose/ui/Modifier;", "stops", "j", "(Ljava/util/List;Ljava/util/List;)[Lkotlin/Pair;", "calculatedSize", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xa3.b */
/* loaded from: classes7.dex */
public final class C81911b {

    /* compiled from: EGDSScrim.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "layoutCoordinates", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: xa3.b$a */
    public static final class a extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<C42769r> f338753d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<C42769r> interfaceC53449i1) {
            super(1);
            this.f338753d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m259405a(@NotNull InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            C81911b.m259386c(this.f338753d, layoutCoordinates.mo14052b());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m259405a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSScrim.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: xa3.b$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3154b0 f338754d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC3154b0 abstractC3154b0) {
            super(1);
            this.f338754d = abstractC3154b0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53927c.f216204a.m168946a(semantics, this.f338754d);
            C77035t.m241666u0(semantics, "EGDSScrim");
        }
    }

    /* compiled from: EGDSScrim.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xa3.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC6422c f338755d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f338756e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f338757f;

        /* renamed from: g */
        public final /* synthetic */ int f338758g;

        /* renamed from: h */
        public final /* synthetic */ int f338759h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC6422c abstractC6422c, Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f338755d = abstractC6422c;
            this.f338756e = modifier;
            this.f338757f = function2;
            this.f338758g = i14;
            this.f338759h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C81911b.m259384a(this.f338755d, this.f338756e, this.f338757f, interfaceC3048a, C53512x1.m167679a(this.f338758g | 1), this.f338759h);
        }
    }

    /* compiled from: EGDSScrim.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xa3.b$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f338760d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f338761e;

        /* renamed from: f */
        public final /* synthetic */ int f338762f;

        /* renamed from: g */
        public final /* synthetic */ int f338763g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Modifier modifier, int i14, int i15) {
            super(2);
            this.f338760d = function2;
            this.f338761e = modifier;
            this.f338762f = i14;
            this.f338763g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C81911b.m259387d(this.f338760d, this.f338761e, interfaceC3048a, C53512x1.m167679a(this.f338762f | 1), this.f338763g);
        }
    }

    /* compiled from: EGDSScrim.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xa3.b$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f338764d;

        /* renamed from: e */
        public final /* synthetic */ String f338765e;

        /* renamed from: f */
        public final /* synthetic */ String f338766f;

        /* renamed from: g */
        public final /* synthetic */ String f338767g;

        /* renamed from: h */
        public final /* synthetic */ int f338768h;

        /* renamed from: i */
        public final /* synthetic */ int f338769i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Modifier modifier, String str, String str2, String str3, int i14, int i15) {
            super(2);
            this.f338764d = modifier;
            this.f338765e = str;
            this.f338766f = str2;
            this.f338767g = str3;
            this.f338768h = i14;
            this.f338769i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C81911b.m259388e(this.f338764d, this.f338765e, this.f338766f, this.f338767g, interfaceC3048a, C53512x1.m167679a(this.f338768h | 1), this.f338769i);
        }
    }

    /* compiled from: EGDSScrim.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: xa3.b$f */
    public static final class f extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3154b0 f338770d;

        /* renamed from: e */
        public final /* synthetic */ float f338771e;

        /* renamed from: f */
        public final /* synthetic */ int f338772f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC3154b0 abstractC3154b0, float f14, int i14) {
            super(1);
            this.f338770d = abstractC3154b0;
            this.f338771e = f14;
            this.f338772f = i14;
        }

        /* renamed from: a */
        public final void m259406a(@NotNull InterfaceC26241c drawWithContent) {
            Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
            drawWithContent.mo77875z0();
            InterfaceC26244f.m77878K0(drawWithContent, this.f338770d, 0L, 0L, this.f338771e, null, null, this.f338772f, 54, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m259406a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0254  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259384a(@org.jetbrains.annotations.NotNull bd3.AbstractC6422c r25, androidx.compose.p019ui.Modifier r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xa3.C81911b.m259384a(bd3.c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final long m259385b(InterfaceC53449i1<C42769r> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: c */
    public static final void m259386c(InterfaceC53449i1<C42769r> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C42769r.m134841b(j14));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259387d(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xa3.C81911b.m259387d(kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e7  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259388e(androidx.compose.p019ui.Modifier r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, androidx.compose.runtime.InterfaceC3048a r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xa3.C81911b.m259388e(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final AbstractC3154b0 m259392i(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-683321756);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-683321756, i14, -1, "com.expediagroup.egds.components.core.composables.scrim.bottomGradient (EGDSScrim.kt:179)");
        }
        AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
        Pair<Float, Color>[] pairArrM259398o = m259398o(C6424e.f33434a.m27907b(interfaceC3048a, 6), C18376R.array.scrim__bottom__gradient_stops, interfaceC3048a, 8);
        AbstractC3154b0 abstractC3154b0M13222n = AbstractC3154b0.Companion.m13222n(companion, (Pair[]) Arrays.copyOf(pairArrM259398o, pairArrM259398o.length), 0.0f, 0.0f, 0, 14, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC3154b0M13222n;
    }

    /* renamed from: j */
    public static final Pair<Float, Color>[] m259393j(List<Color> list, List<Float> list2) {
        List<Float> list3 = list2;
        Iterator<T> it = list3.iterator();
        List<Color> list4 = list;
        Iterator<T> it4 = list4.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C41064g.m123540y(list3, 10), C41064g.m123540y(list4, 10)));
        while (it.hasNext() && it4.hasNext()) {
            arrayList.add(TuplesKt.m122991a(Float.valueOf(((Number) it.next()).floatValue() / ((Number) CollectionsKt.m123304G0(list2)).floatValue()), Color.m13116j(((Color) it4.next()).getValue())));
        }
        return (Pair[]) arrayList.toArray(new Pair[0]);
    }

    /* renamed from: k */
    public static final AbstractC3154b0 m259394k(AbstractC6422c.b bVar, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        AbstractC3154b0 abstractC3154b0M259402s;
        interfaceC3048a.mo12271u(1831143903);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1831143903, i14, -1, "com.expediagroup.egds.components.core.composables.scrim.getLeadingBrush (EGDSScrim.kt:281)");
        }
        if (bVar.getTheme() == EnumC6421b.f33421d) {
            interfaceC3048a.mo12271u(1220248561);
            abstractC3154b0M259402s = m259401r(bVar.getScrimWidth(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1220307151);
            abstractC3154b0M259402s = m259402s(bVar.getScrimWidth(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC3154b0M259402s;
    }

    /* renamed from: l */
    public static final float m259395l(AbstractC6423d abstractC6423d, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1130144028);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1130144028, i14, -1, "com.expediagroup.egds.components.core.composables.scrim.getLeadingGradientStartX (EGDSScrim.kt:255)");
        }
        if (!(abstractC6423d instanceof AbstractC6423d.a)) {
            throw new NoWhenBranchMatchedException();
        }
        float fMo6765w1 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(((AbstractC6423d.a) abstractC6423d).getWidth());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo6765w1;
    }

    /* renamed from: m */
    public static final AbstractC3154b0 m259396m(AbstractC6422c.d dVar, long j14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        AbstractC3154b0 abstractC3154b0M259399p;
        interfaceC3048a.mo12271u(1746907319);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1746907319, i14, -1, "com.expediagroup.egds.components.core.composables.scrim.getTrailingBrush (EGDSScrim.kt:290)");
        }
        if (dVar.getTheme() == EnumC6421b.f33422e) {
            interfaceC3048a.mo12271u(943173290);
            abstractC3154b0M259399p = m259400q(dVar.getScrimWidth(), j14, interfaceC3048a, i14 & 112);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(943244652);
            abstractC3154b0M259399p = m259399p(dVar.getScrimWidth(), j14, interfaceC3048a, i14 & 112);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC3154b0M259399p;
    }

    /* renamed from: n */
    public static final float m259397n(AbstractC6423d abstractC6423d, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-879305414);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-879305414, i14, -1, "com.expediagroup.egds.components.core.composables.scrim.getTrailingGradientStartX (EGDSScrim.kt:268)");
        }
        if (!(abstractC6423d instanceof AbstractC6423d.a)) {
            throw new NoWhenBranchMatchedException();
        }
        float fM134846g = C42769r.m134846g(j14) - ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(((AbstractC6423d.a) abstractC6423d).getWidth());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134846g;
    }

    /* renamed from: o */
    public static final Pair<Float, Color>[] m259398o(List<Color> list, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        float dimension;
        interfaceC3048a.mo12271u(1535122849);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1535122849, i15, -1, "com.expediagroup.egds.components.core.composables.scrim.gradientColorStops (EGDSScrim.kt:240)");
        }
        TypedArray typedArrayObtainTypedArray = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().obtainTypedArray(i14);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i16 = 0; i16 < length; i16++) {
            int type = typedArrayObtainTypedArray.getType(i16);
            if (type == 4) {
                dimension = typedArrayObtainTypedArray.getFloat(i16, 0.0f);
            } else if (type == 5) {
                dimension = typedArrayObtainTypedArray.getDimension(i16, 0.0f);
            } else {
                if (type != 16) {
                    throw new InvalidParameterException();
                }
                dimension = typedArrayObtainTypedArray.getFloat(i16, 0.0f);
            }
            arrayList.add(Float.valueOf(dimension));
        }
        typedArrayObtainTypedArray.recycle();
        Pair<Float, Color>[] pairArrM259393j = m259393j(list, arrayList);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pairArrM259393j;
    }

    /* renamed from: p */
    public static final AbstractC3154b0 m259399p(AbstractC6423d abstractC6423d, long j14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-232211547);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-232211547, i14, -1, "com.expediagroup.egds.components.core.composables.scrim.leftPrimaryGradient (EGDSScrim.kt:189)");
        }
        AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
        Pair<Float, Color>[] pairArrM259398o = m259398o(C6424e.f33434a.m27908c(interfaceC3048a, 6), C18376R.array.scrim__left__primary__gradient_stops, interfaceC3048a, 8);
        AbstractC3154b0 abstractC3154b0M13217d = AbstractC3154b0.Companion.m13217d(companion, (Pair[]) Arrays.copyOf(pairArrM259398o, pairArrM259398o.length), m259397n(abstractC6423d, j14, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT), Float.POSITIVE_INFINITY, 0, 8, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC3154b0M13217d;
    }

    /* renamed from: q */
    public static final AbstractC3154b0 m259400q(AbstractC6423d abstractC6423d, long j14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1292549555);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1292549555, i14, -1, "com.expediagroup.egds.components.core.composables.scrim.leftSecondaryGradient (EGDSScrim.kt:201)");
        }
        AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
        Pair<Float, Color>[] pairArrM259398o = m259398o(C6424e.f33434a.m27909d(interfaceC3048a, 6), C18376R.array.scrim__left__secondary__gradient_stops, interfaceC3048a, 8);
        AbstractC3154b0 abstractC3154b0M13217d = AbstractC3154b0.Companion.m13217d(companion, (Pair[]) Arrays.copyOf(pairArrM259398o, pairArrM259398o.length), m259397n(abstractC6423d, j14, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT), Float.POSITIVE_INFINITY, 0, 8, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC3154b0M13217d;
    }

    /* renamed from: r */
    public static final AbstractC3154b0 m259401r(AbstractC6423d abstractC6423d, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1121637542);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1121637542, i14, -1, "com.expediagroup.egds.components.core.composables.scrim.rightPrimaryGradient (EGDSScrim.kt:213)");
        }
        AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
        Pair<Float, Color>[] pairArrM259398o = m259398o(C6424e.f33434a.m27911f(interfaceC3048a, 6), C18376R.array.scrim__right__primary__gradient_stops, interfaceC3048a, 8);
        AbstractC3154b0 abstractC3154b0M13217d = AbstractC3154b0.Companion.m13217d(companion, (Pair[]) Arrays.copyOf(pairArrM259398o, pairArrM259398o.length), m259395l(abstractC6423d, interfaceC3048a, i14 & 14), 0.0f, 0, 8, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC3154b0M13217d;
    }

    /* renamed from: s */
    public static final AbstractC3154b0 m259402s(AbstractC6423d abstractC6423d, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1512956200);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1512956200, i14, -1, "com.expediagroup.egds.components.core.composables.scrim.rightSecondaryGradient (EGDSScrim.kt:225)");
        }
        AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
        Pair<Float, Color>[] pairArrM259398o = m259398o(C6424e.f33434a.m27912g(interfaceC3048a, 6), C18376R.array.scrim__right__secondary__gradient_stops, interfaceC3048a, 8);
        AbstractC3154b0 abstractC3154b0M13217d = AbstractC3154b0.Companion.m13217d(companion, (Pair[]) Arrays.copyOf(pairArrM259398o, pairArrM259398o.length), m259395l(abstractC6423d, interfaceC3048a, i14 & 14), 0.0f, 0, 8, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC3154b0M13217d;
    }

    /* renamed from: t */
    public static final Modifier m259403t(Modifier modifier, AbstractC3154b0 abstractC3154b0, float f14, int i14) {
        return C3082j.m12849d(modifier, new f(abstractC3154b0, f14, i14));
    }

    /* renamed from: u */
    public static /* synthetic */ Modifier m259404u(Modifier modifier, AbstractC3154b0 abstractC3154b0, float f14, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            f14 = 1.0f;
        }
        if ((i15 & 4) != 0) {
            i14 = InterfaceC26244f.INSTANCE.m77896a();
        }
        return m259403t(modifier, abstractC3154b0, f14, i14);
    }
}
