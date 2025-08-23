package androidx.compose.p019ui;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComposedModifier.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aE\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\u00020\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\f\u001a\u001b\u0010\u000e\u001a\u00020\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/r1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "factory", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/a;", "modifier", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "e", "d", "g", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.f */
/* loaded from: classes.dex */
public final class C3093f {

    /* compiled from: ComposedModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/Modifier$Element;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier$Element;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.f$a */
    public static final class a extends Lambda implements Function1<Modifier.Element, Boolean> {

        /* renamed from: d */
        public static final a f17921d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull Modifier.Element element) {
            return Boolean.valueOf(!(element instanceof ComposedModifier));
        }
    }

    /* compiled from: ComposedModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "acc", "Landroidx/compose/ui/Modifier$Element;", ModuleResponse.JSON_PROPERTY_ELEMENT, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier$Element;)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.f$b */
    public static final class b extends Lambda implements Function2<Modifier, Modifier.Element, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3048a f17922d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3048a interfaceC3048a) {
            super(2);
            this.f17922d = interfaceC3048a;
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Modifier invoke(@NotNull Modifier modifier, @NotNull Modifier.Element element) {
            boolean z14 = element instanceof ComposedModifier;
            Modifier modifierM12882e = element;
            if (z14) {
                Function3<Modifier, InterfaceC3048a, Integer, Modifier> factory = ((ComposedModifier) element).getFactory();
                Intrinsics.m123813h(factory, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                modifierM12882e = C3093f.m12882e(this.f17922d, (Modifier) ((Function3) TypeIntrinsics.m123877f(factory, 3)).invoke(Modifier.INSTANCE, this.f17922d, 0));
            }
            return modifier.then(modifierM12882e);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m12879b(@NotNull Modifier modifier, @NotNull Function1<? super C3523r1, Unit> function1, @NotNull Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, ? extends Modifier> function3) {
        return modifier.then(new ComposedModifier(function1, function3));
    }

    /* renamed from: c */
    public static /* synthetic */ Modifier m12880c(Modifier modifier, Function1 function1, Function3 function3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = C3513p1.m15202a();
        }
        return m12879b(modifier, function1, function3);
    }

    /* renamed from: e */
    public static final Modifier m12882e(InterfaceC3048a interfaceC3048a, Modifier modifier) {
        if (modifier.all(a.f17921d)) {
            return modifier;
        }
        interfaceC3048a.mo12197N(1219399079);
        Modifier modifier2 = (Modifier) modifier.foldIn(Modifier.INSTANCE, new b(interfaceC3048a));
        interfaceC3048a.mo12221Z();
        return modifier2;
    }

    @JvmName
    @NotNull
    /* renamed from: f */
    public static final Modifier m12883f(@NotNull InterfaceC3048a interfaceC3048a, @NotNull Modifier modifier) {
        interfaceC3048a.mo12271u(439770924);
        Modifier modifierM12882e = m12882e(interfaceC3048a, modifier);
        interfaceC3048a.mo12262r();
        return modifierM12882e;
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m12884g(@NotNull InterfaceC3048a interfaceC3048a, @NotNull Modifier modifier) {
        return modifier == Modifier.INSTANCE ? modifier : m12883f(interfaceC3048a, new CompositionLocalMapInjectionElement(interfaceC3048a.mo12239i()).then(modifier));
    }
}
