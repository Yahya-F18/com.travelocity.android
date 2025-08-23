package yc3;

import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71327f;
import yc3.AbstractC85220d;

/* compiled from: EGDSPaymentImageType.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000b\tB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010\u0082\u0001\u0002\u0011\u0012¨\u0006\u0013"}, m122960d2 = {"Lyc3/a;", "", "Lyc3/d;", "size", "Landroidx/compose/ui/layout/l;", "contentScale", "<init>", "(Lyc3/d;Landroidx/compose/ui/layout/l;)V", "Lyc3/e;", "b", "(Landroidx/compose/runtime/a;I)Lyc3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyc3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lyc3/d;", "Landroidx/compose/ui/layout/l;", "()Landroidx/compose/ui/layout/l;", "Lyc3/a$a;", "Lyc3/a$b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yc3.a */
/* loaded from: classes7.dex */
public abstract class AbstractC85217a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC85220d size;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3323l contentScale;

    /* compiled from: EGDSPaymentImageType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyc3/a$a;", "Lyc3/a;", "Lyc3/d;", "size", "<init>", "(Lyc3/d;)V", "Lyc3/e;", "b", "(Landroidx/compose/runtime/a;I)Lyc3/e;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yc3.a$a */
    public static final class a extends AbstractC85217a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull AbstractC85220d size) {
            super(size, InterfaceC3323l.INSTANCE.m14104b(), null);
            Intrinsics.checkNotNullParameter(size, "size");
        }

        @Override // yc3.AbstractC85217a
        @NotNull
        /* renamed from: b */
        public EGDSPaymentTypeSpacingDimens mo267862b(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-509417126);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-509417126, i14, -1, "com.expediagroup.egds.components.core.model.paymentType.EGDSPaymentImageType.Icon.getImageSpacing (EGDSPaymentImageType.kt:37)");
            }
            EGDSPaymentTypeSpacingDimens eGDSPaymentTypeSpacingDimens = new EGDSPaymentTypeSpacingDimens(C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b), C42759h.m134762p(C42759h.m134762p(C71327f.m223050a(getSize().getDimens().getWidth(), interfaceC3048a, 0) - C71327f.m223050a(getSize().getDimens().getHeight(), interfaceC3048a, 0)) / 2), null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return eGDSPaymentTypeSpacingDimens;
        }
    }

    /* compiled from: EGDSPaymentImageType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyc3/a$b;", "Lyc3/a;", "Lyc3/d;", "size", "<init>", "(Lyc3/d;)V", "Lyc3/e;", "b", "(Landroidx/compose/runtime/a;I)Lyc3/e;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: yc3.a$b */
    public static final class b extends AbstractC85217a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull AbstractC85220d size) {
            super(size, InterfaceC3323l.INSTANCE.m14107e(), null);
            Intrinsics.checkNotNullParameter(size, "size");
        }

        @Override // yc3.AbstractC85217a
        @NotNull
        /* renamed from: b */
        public EGDSPaymentTypeSpacingDimens mo267862b(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSPaymentTypeSpacingDimens eGDSPaymentTypeSpacingDimens;
            interfaceC3048a.mo12271u(-1593224786);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1593224786, i14, -1, "com.expediagroup.egds.components.core.model.paymentType.EGDSPaymentImageType.Mark.getImageSpacing (EGDSPaymentImageType.kt:18)");
            }
            AbstractC85220d size = getSize();
            if (Intrinsics.m123810e(size, AbstractC85220d.b.f350840b)) {
                interfaceC3048a.mo12271u(-83608001);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                eGDSPaymentTypeSpacingDimens = new EGDSPaymentTypeSpacingDimens(c18518c.m48371h3(interfaceC3048a, i15), c18518c.m48363g3(interfaceC3048a, i15), null);
                interfaceC3048a.mo12262r();
            } else {
                if (!Intrinsics.m123810e(size, AbstractC85220d.a.f350839b)) {
                    interfaceC3048a.mo12271u(-695456902);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-83362977);
                C18518c c18518c2 = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                eGDSPaymentTypeSpacingDimens = new EGDSPaymentTypeSpacingDimens(c18518c2.m48355f3(interfaceC3048a, i16), c18518c2.m48347e3(interfaceC3048a, i16), null);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return eGDSPaymentTypeSpacingDimens;
        }
    }

    public /* synthetic */ AbstractC85217a(AbstractC85220d abstractC85220d, InterfaceC3323l interfaceC3323l, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC85220d, interfaceC3323l);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC3323l getContentScale() {
        return this.contentScale;
    }

    @NotNull
    /* renamed from: b */
    public abstract EGDSPaymentTypeSpacingDimens mo267862b(InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC85220d getSize() {
        return this.size;
    }

    public AbstractC85217a(AbstractC85220d abstractC85220d, InterfaceC3323l interfaceC3323l) {
        this.size = abstractC85220d;
        this.contentScale = interfaceC3323l;
    }
}
