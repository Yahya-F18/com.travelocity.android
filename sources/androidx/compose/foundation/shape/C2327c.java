package androidx.compose.foundation.shape;

import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: GenericShape.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BJ\u0012A\u0010\f\u001a=\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0002¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bRO\u0010\f\u001a=\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0002¢\u0006\u0002\b\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/shape/c;", "Landroidx/compose/ui/graphics/f2;", "Lkotlin/Function3;", "Landroidx/compose/ui/graphics/l1;", "Ld1/m;", "Lkotlin/ParameterName;", "name", "size", "Ll2/t;", "layoutDirection", "", "Lkotlin/ExtensionFunctionType;", "builder", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Ll2/d;", "density", "Landroidx/compose/ui/graphics/h1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/t;Ll2/d;)Landroidx/compose/ui/graphics/h1;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/jvm/functions/Function3;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.shape.c */
/* loaded from: classes.dex */
public final class C2327c implements InterfaceC3172f2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function3<InterfaceC3195l1, C21067m, EnumC42771t, Unit> builder;

    /* JADX WARN: Multi-variable type inference failed */
    public C2327c(@NotNull Function3<? super InterfaceC3195l1, ? super C21067m, ? super EnumC42771t, Unit> function3) {
        this.builder = function3;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3172f2
    @NotNull
    /* renamed from: a */
    public AbstractC3179h1 mo8675a(long size, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density) {
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        this.builder.invoke(interfaceC3195l1M13537a, C21067m.m61962c(size), layoutDirection);
        interfaceC3195l1M13537a.close();
        return new AbstractC3179h1.a(interfaceC3195l1M13537a);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        C2327c c2327c = other instanceof C2327c ? (C2327c) other : null;
        return (c2327c != null ? c2327c.builder : null) == this.builder;
    }

    public int hashCode() {
        return this.builder.hashCode();
    }
}
