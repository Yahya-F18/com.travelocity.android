package com.egcomponents.avatargroup;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.egcomponents.avatargroup.EGAvatarGroup;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;

/* compiled from: EGAvatarGroup.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR+\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R7\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR/\u0010#\u001a\u0004\u0018\u00010\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lcom/egcomponents/avatargroup/EGAvatarGroup;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Content", "(Landroidx/compose/runtime/a;I)V", "Lub3/b;", "<set-?>", "d", "Ln0/i1;", "getSize", "()Lub3/b;", "setSize", "(Lub3/b;)V", "size", "", "", "e", "getAvatars", "()Ljava/util/List;", "setAvatars", "(Ljava/util/List;)V", "avatars", PhoneLaunchActivity.TAG, "getAvatarsClickLabel", "()Ljava/lang/String;", "setAvatarsClickLabel", "(Ljava/lang/String;)V", "avatarsClickLabel", "Lkotlin/Function0;", "g", "Lkotlin/jvm/functions/Function0;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "setOnClick", "(Lkotlin/jvm/functions/Function0;)V", "onClick", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGAvatarGroup extends AbstractComposeView {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 size;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 avatars;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 avatarsClickLabel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onClick;

    /* compiled from: EGAvatarGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.egcomponents.avatargroup.EGAvatarGroup$a */
    public static final class C9495a implements Function2<InterfaceC3048a, Integer, Unit> {
        public C9495a() {
        }

        /* renamed from: h */
        public static final Unit m37122h(EGAvatarGroup eGAvatarGroup, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241598D0(clearAndSetSemantics, true);
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
            C77035t.m241632d0(clearAndSetSemantics, CollectionsKt.m123302E0(eGAvatarGroup.getAvatars(), null, null, null, 0, null, null, 63, null));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m37123g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(121895421, i14, -1, "com.egcomponents.avatargroup.EGAvatarGroup.Content.<anonymous> (EGAvatarGroup.kt:38)");
            }
            final EGAvatarGroup eGAvatarGroup = EGAvatarGroup.this;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (eGAvatarGroup.getAvatars().size() == 1) {
                interfaceC3048a.mo12271u(989070444);
                C18407a.m45697b(new AbstractC75423c.c((String) CollectionsKt.m123361v0(eGAvatarGroup.getAvatars())), eGAvatarGroup.getSize(), C2258n.m8471d(companion, false, null, C77024i.m241438h(C77024i.INSTANCE.m241445a()), eGAvatarGroup.getOnClick(), 3, null), false, interfaceC3048a, 3072, 0);
                interfaceC3048a.mo12262r();
            } else if (eGAvatarGroup.getAvatars().size() > 1) {
                interfaceC3048a.mo12271u(989417551);
                List<String> avatars = eGAvatarGroup.getAvatars();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(avatars, 10));
                Iterator<T> it = avatars.iterator();
                while (it.hasNext()) {
                    arrayList.add(new AbstractC75423c.c((String) it.next()));
                }
                EnumC75422b size = eGAvatarGroup.getSize();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-106623140);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(eGAvatarGroup);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: l23.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EGAvatarGroup.C9495a.m37122h(eGAvatarGroup, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                EGDSAvatarGroupKt.m45689a(arrayList, size, C2258n.m8471d(C77028m.m241495c(companion3, (Function1) objMo12199O), false, null, null, eGAvatarGroup.getOnClick(), 7, null), 0, null, interfaceC3048a, 0, 24);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(989962438);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37123g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGAvatarGroup(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: b */
    public static final Unit m37120b() {
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void Content(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-801911406);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-801911406, i14, -1, "com.egcomponents.avatargroup.EGAvatarGroup.Content (EGAvatarGroup.kt:36)");
        }
        kotlin.Function0.m31514c(C76975c.m241308e(121895421, true, new C9495a(), interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final List<String> getAvatars() {
        return (List) this.avatars.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getAvatarsClickLabel() {
        return (String) this.avatarsClickLabel.getValue();
    }

    @NotNull
    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final EnumC75422b getSize() {
        return (EnumC75422b) this.size.getValue();
    }

    public final void setAvatars(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.avatars.setValue(list);
    }

    public final void setAvatarsClickLabel(String str) {
        this.avatarsClickLabel.setValue(str);
    }

    public final void setOnClick(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onClick = function0;
    }

    public final void setSize(@NotNull EnumC75422b enumC75422b) {
        Intrinsics.checkNotNullParameter(enumC75422b, "<set-?>");
        this.size.setValue(enumC75422b);
    }

    public /* synthetic */ EGAvatarGroup(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGAvatarGroup(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        this.size = C53513x2.m167685f(EnumC75422b.f305395k, null, 2, null);
        this.avatars = C53513x2.m167685f(C41063f.m123527n(), null, 2, null);
        this.avatarsClickLabel = C53513x2.m167685f(null, null, 2, null);
        this.onClick = new Function0() { // from class: l23.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EGAvatarGroup.m37120b();
            }
        };
    }
}
