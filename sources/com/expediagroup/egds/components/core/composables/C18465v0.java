package com.expediagroup.egds.components.core.composables;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;
import p724x1.TextLayoutResult;

/* compiled from: EGDSText.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aV\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a`\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aV\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a`\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd3/a;", "egdsTextStyle", "Landroidx/compose/ui/Modifier;", "modifier", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "maxLines", "Lkotlin/Function1;", "Lx1/o0;", "", "onTextLayout", "b", "(Lx1/d;Lmd3/a;Landroidx/compose/ui/Modifier;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "minLines", "d", "(Lx1/d;Lmd3/a;Landroidx/compose/ui/Modifier;IIILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lmd3/a;Landroidx/compose/ui/Modifier;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lmd3/a;Landroidx/compose/ui/Modifier;IIILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.v0 */
/* loaded from: classes7.dex */
public final class C18465v0 {

    /* compiled from: EGDSText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.v0$a */
    public static final class a extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final a f58369d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m46472a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m46472a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.v0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f58370d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f58371e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f58372f;

        /* renamed from: g */
        public final /* synthetic */ int f58373g;

        /* renamed from: h */
        public final /* synthetic */ int f58374h;

        /* renamed from: i */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f58375i;

        /* renamed from: j */
        public final /* synthetic */ int f58376j;

        /* renamed from: k */
        public final /* synthetic */ int f58377k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C81400d c81400d, AbstractC52073a abstractC52073a, Modifier modifier, int i14, int i15, Function1<? super TextLayoutResult, Unit> function1, int i16, int i17) {
            super(2);
            this.f58370d = c81400d;
            this.f58371e = abstractC52073a;
            this.f58372f = modifier;
            this.f58373g = i14;
            this.f58374h = i15;
            this.f58375i = function1;
            this.f58376j = i16;
            this.f58377k = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18465v0.m46469b(this.f58370d, this.f58371e, this.f58372f, this.f58373g, this.f58374h, this.f58375i, interfaceC3048a, C53512x1.m167679a(this.f58376j | 1), this.f58377k);
        }
    }

    /* compiled from: EGDSText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.v0$c */
    public static final class c extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final c f58378d = new c();

        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m46473a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m46473a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.v0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f58379d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f58380e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f58381f;

        /* renamed from: g */
        public final /* synthetic */ int f58382g;

        /* renamed from: h */
        public final /* synthetic */ int f58383h;

        /* renamed from: i */
        public final /* synthetic */ int f58384i;

        /* renamed from: j */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f58385j;

        /* renamed from: k */
        public final /* synthetic */ int f58386k;

        /* renamed from: l */
        public final /* synthetic */ int f58387l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(C81400d c81400d, AbstractC52073a abstractC52073a, Modifier modifier, int i14, int i15, int i16, Function1<? super TextLayoutResult, Unit> function1, int i17, int i18) {
            super(2);
            this.f58379d = c81400d;
            this.f58380e = abstractC52073a;
            this.f58381f = modifier;
            this.f58382g = i14;
            this.f58383h = i15;
            this.f58384i = i16;
            this.f58385j = function1;
            this.f58386k = i17;
            this.f58387l = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18465v0.m46471d(this.f58379d, this.f58380e, this.f58381f, this.f58382g, this.f58383h, this.f58384i, this.f58385j, interfaceC3048a, C53512x1.m167679a(this.f58386k | 1), this.f58387l);
        }
    }

    /* compiled from: EGDSText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.v0$e */
    public static final class e extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final e f58388d = new e();

        public e() {
            super(1);
        }

        /* renamed from: a */
        public final void m46474a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m46474a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.v0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58389d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f58390e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f58391f;

        /* renamed from: g */
        public final /* synthetic */ int f58392g;

        /* renamed from: h */
        public final /* synthetic */ int f58393h;

        /* renamed from: i */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f58394i;

        /* renamed from: j */
        public final /* synthetic */ int f58395j;

        /* renamed from: k */
        public final /* synthetic */ int f58396k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(String str, AbstractC52073a abstractC52073a, Modifier modifier, int i14, int i15, Function1<? super TextLayoutResult, Unit> function1, int i16, int i17) {
            super(2);
            this.f58389d = str;
            this.f58390e = abstractC52073a;
            this.f58391f = modifier;
            this.f58392g = i14;
            this.f58393h = i15;
            this.f58394i = function1;
            this.f58395j = i16;
            this.f58396k = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18465v0.m46468a(this.f58389d, this.f58390e, this.f58391f, this.f58392g, this.f58393h, this.f58394i, interfaceC3048a, C53512x1.m167679a(this.f58395j | 1), this.f58396k);
        }
    }

    /* compiled from: EGDSText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.v0$g */
    public static final class g extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final g f58397d = new g();

        public g() {
            super(1);
        }

        /* renamed from: a */
        public final void m46475a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m46475a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.v0$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58398d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f58399e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f58400f;

        /* renamed from: g */
        public final /* synthetic */ int f58401g;

        /* renamed from: h */
        public final /* synthetic */ int f58402h;

        /* renamed from: i */
        public final /* synthetic */ int f58403i;

        /* renamed from: j */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f58404j;

        /* renamed from: k */
        public final /* synthetic */ int f58405k;

        /* renamed from: l */
        public final /* synthetic */ int f58406l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(String str, AbstractC52073a abstractC52073a, Modifier modifier, int i14, int i15, int i16, Function1<? super TextLayoutResult, Unit> function1, int i17, int i18) {
            super(2);
            this.f58398d = str;
            this.f58399e = abstractC52073a;
            this.f58400f = modifier;
            this.f58401g = i14;
            this.f58402h = i15;
            this.f58403i = i16;
            this.f58404j = function1;
            this.f58405k = i17;
            this.f58406l = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18465v0.m46470c(this.f58398d, this.f58399e, this.f58400f, this.f58401g, this.f58402h, this.f58403i, this.f58404j, interfaceC3048a, C53512x1.m167679a(this.f58405k | 1), this.f58406l);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46468a(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull md3.AbstractC52073a r17, androidx.compose.p019ui.Modifier r18, int r19, int r20, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18465v0.m46468a(java.lang.String, md3.a, androidx.compose.ui.Modifier, int, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46469b(@org.jetbrains.annotations.NotNull p724x1.C81400d r26, @org.jetbrains.annotations.NotNull md3.AbstractC52073a r27, androidx.compose.p019ui.Modifier r28, int r29, int r30, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18465v0.m46469b(x1.d, md3.a, androidx.compose.ui.Modifier, int, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46470c(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull md3.AbstractC52073a r18, androidx.compose.p019ui.Modifier r19, int r20, int r21, int r22, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18465v0.m46470c(java.lang.String, md3.a, androidx.compose.ui.Modifier, int, int, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011e  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46471d(@org.jetbrains.annotations.NotNull p724x1.C81400d r52, @org.jetbrains.annotations.NotNull md3.AbstractC52073a r53, androidx.compose.p019ui.Modifier r54, int r55, int r56, int r57, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r58, androidx.compose.runtime.InterfaceC3048a r59, int r60, int r61) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18465v0.m46471d(x1.d, md3.a, androidx.compose.ui.Modifier, int, int, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }
}
