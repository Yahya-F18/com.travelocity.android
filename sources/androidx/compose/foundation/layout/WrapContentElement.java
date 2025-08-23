package androidx.compose.foundation.layout;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.EnumC42771t;

/* compiled from: Size.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0015*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%¨\u0006("}, m122960d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/g2;", "Landroidx/compose/foundation/layout/v;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "", "unbounded", "Lkotlin/Function2;", "Ll2/r;", "Ll2/t;", "Ll2/n;", "alignmentCallback", "", "align", "", "inspectorName", "<init>", "(Landroidx/compose/foundation/layout/v;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V", "create", "()Landroidx/compose/foundation/layout/g2;", "node", "", "update", "(Landroidx/compose/foundation/layout/g2;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/layout/v;", "Z", "Lkotlin/jvm/functions/Function2;", "Ljava/lang/Object;", "Ljava/lang/String;", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class WrapContentElement extends ModifierNodeElement<C2011g2> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Object align;

    @NotNull
    private final Function2<C42769r, EnumC42771t, C42765n> alignmentCallback;

    @NotNull
    private final EnumC2053v direction;

    @NotNull
    private final String inspectorName;
    private final boolean unbounded;

    /* compiled from: Size.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/foundation/layout/WrapContentElement$a;", "", "<init>", "()V", "Landroidx/compose/ui/c$b;", "align", "", "unbounded", "Landroidx/compose/foundation/layout/WrapContentElement;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/c$b;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/c$c;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/c;", "b", "(Landroidx/compose/ui/c;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.WrapContentElement$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: Size.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Ll2/r;", "size", "Ll2/t;", "<anonymous parameter 1>", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/t;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.layout.WrapContentElement$a$a */
        public static final class a extends Lambda implements Function2<C42769r, EnumC42771t, C42765n> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC3070c.c f9968d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC3070c.c cVar) {
                super(2);
                this.f9968d = cVar;
            }

            /* renamed from: a */
            public final long m7238a(long j14, @NotNull EnumC42771t enumC42771t) {
                return C42766o.m134819a(0, this.f9968d.mo12814a(0, C42769r.m134845f(j14)));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ C42765n invoke(C42769r c42769r, EnumC42771t enumC42771t) {
                return C42765n.m134802b(m7238a(c42769r.getPackedValue(), enumC42771t));
            }
        }

        /* compiled from: Size.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Ll2/r;", "size", "Ll2/t;", "layoutDirection", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/t;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.layout.WrapContentElement$a$b */
        public static final class b extends Lambda implements Function2<C42769r, EnumC42771t, C42765n> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC3070c f9969d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC3070c interfaceC3070c) {
                super(2);
                this.f9969d = interfaceC3070c;
            }

            /* renamed from: a */
            public final long m7239a(long j14, @NotNull EnumC42771t enumC42771t) {
                return this.f9969d.mo12797a(C42769r.INSTANCE.m134850a(), j14, enumC42771t);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ C42765n invoke(C42769r c42769r, EnumC42771t enumC42771t) {
                return C42765n.m134802b(m7239a(c42769r.getPackedValue(), enumC42771t));
            }
        }

        /* compiled from: Size.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Ll2/r;", "size", "Ll2/t;", "layoutDirection", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/t;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.layout.WrapContentElement$a$c */
        public static final class c extends Lambda implements Function2<C42769r, EnumC42771t, C42765n> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC3070c.b f9970d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC3070c.b bVar) {
                super(2);
                this.f9970d = bVar;
            }

            /* renamed from: a */
            public final long m7240a(long j14, @NotNull EnumC42771t enumC42771t) {
                return C42766o.m134819a(this.f9970d.mo12813a(0, C42769r.m134846g(j14), enumC42771t), 0);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ C42765n invoke(C42769r c42769r, EnumC42771t enumC42771t) {
                return C42765n.m134802b(m7240a(c42769r.getPackedValue(), enumC42771t));
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WrapContentElement m7235a(@NotNull InterfaceC3070c.c align, boolean unbounded) {
            return new WrapContentElement(EnumC2053v.Vertical, unbounded, new a(align), align, "wrapContentHeight");
        }

        @NotNull
        /* renamed from: b */
        public final WrapContentElement m7236b(@NotNull InterfaceC3070c align, boolean unbounded) {
            return new WrapContentElement(EnumC2053v.Both, unbounded, new b(align), align, "wrapContentSize");
        }

        @NotNull
        /* renamed from: c */
        public final WrapContentElement m7237c(@NotNull InterfaceC3070c.b align, boolean unbounded) {
            return new WrapContentElement(EnumC2053v.Horizontal, unbounded, new c(align), align, "wrapContentWidth");
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(@NotNull EnumC2053v enumC2053v, boolean z14, @NotNull Function2<? super C42769r, ? super EnumC42771t, C42765n> function2, @NotNull Object obj, @NotNull String str) {
        this.direction = enumC2053v;
        this.unbounded = z14;
        this.alignmentCallback = function2;
        this.align = obj;
        this.inspectorName = str;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || WrapContentElement.class != other.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) other;
        return this.direction == wrapContentElement.direction && this.unbounded == wrapContentElement.unbounded && Intrinsics.m123810e(this.align, wrapContentElement.align);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        return (((this.direction.hashCode() * 31) + Boolean.hashCode(this.unbounded)) * 31) + this.align.hashCode();
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d(this.inspectorName);
        c3523r1.getProperties().m15356c("align", this.align);
        c3523r1.getProperties().m15356c("unbounded", Boolean.valueOf(this.unbounded));
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C2011g2 getNode() {
        return new C2011g2(this.direction, this.unbounded, this.alignmentCallback);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C2011g2 node) {
        node.m7451J1(this.direction);
        node.m7452K1(this.unbounded);
        node.m7450I1(this.alignmentCallback);
    }
}
