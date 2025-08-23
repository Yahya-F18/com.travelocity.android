package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.PropertyTypeStoreFrontAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexAttemptAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexSuccessAction;
import com.expedia.bookings.androidcommon.composer.PropertyTypesCarouselBlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.PropertyTypesCarouselItem;
import com.expedia.bookings.data.SuggestionResultType;
import d72.C21332r;
import d72.PropertyTypeAction;
import java.util.Map;
import kotlin.C53473n2;
import kotlin.Function0;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PropertyTypesCarouselBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/PropertyTypesCarouselBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/PropertyTypesCarouselItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/PropertyTypesCarouselItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PropertyTypesCarouselBlockComposer extends AbstractBlockComposer<PropertyTypesCarouselItem> {
    public static final int $stable = 0;

    /* compiled from: PropertyTypesCarouselBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.composer.PropertyTypesCarouselBlockComposer$Content$1 */
    public static final class C101041 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ PropertyTypesCarouselItem $block;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<Object, Unit> $onAction;

        public C101041(Modifier modifier, PropertyTypesCarouselItem propertyTypesCarouselItem, Function1<Object, Unit> function1) {
            this.$modifier = modifier;
            this.$block = propertyTypesCarouselItem;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(PropertyTypesCarouselItem propertyTypesCarouselItem, Function1 function1, boolean z14) {
            String templateComponentId = propertyTypesCarouselItem.getTemplateComponentId();
            if (templateComponentId != null && templateComponentId.length() != 0) {
                function1.invoke(new TemplateComponentAdaptexAttemptAction(propertyTypesCarouselItem.getTemplateComponentId(), z14));
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(Function1 function1, PropertyTypesCarouselItem propertyTypesCarouselItem, PropertyTypeAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            function1.invoke(new PropertyTypeStoreFrontAction(action.getUrl(), action.getAnalytics(), action.getType(), action.getView()));
            String templateComponentId = propertyTypesCarouselItem.getTemplateComponentId();
            if (templateComponentId != null) {
                function1.invoke(new TemplateComponentAdaptexSuccessAction(templateComponentId));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1451921521, i14, -1, "com.expedia.bookings.androidcommon.composer.PropertyTypesCarouselBlockComposer.Content.<anonymous> (PropertyTypesCarouselBlockComposer.kt:26)");
            }
            interfaceC3048a.mo12271u(473828769);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048a.mo12262r();
            if (interfaceC53434f1.getIntValue() < 3) {
                Modifier modifier = this.$modifier;
                interfaceC3048a.mo12271u(473837150);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.$block) | interfaceC3048a.mo12268t(this.$onAction);
                final PropertyTypesCarouselItem propertyTypesCarouselItem = this.$block;
                final Function1<Object, Unit> function1 = this.$onAction;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PropertyTypesCarouselBlockComposer.C101041.invoke$lambda$2$lambda$1(propertyTypesCarouselItem, function1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function1 function12 = (Function1) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(473846155);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12268t(this.$block);
                final Function1<Object, Unit> function13 = this.$onAction;
                final PropertyTypesCarouselItem propertyTypesCarouselItem2 = this.$block;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PropertyTypesCarouselBlockComposer.C101041.invoke$lambda$5$lambda$4(function13, propertyTypesCarouselItem2, (PropertyTypeAction) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C21332r.m62701b(null, null, null, null, false, null, null, null, modifier, interfaceC53434f1, function12, (Function1) objMo12199O3, interfaceC3048a, 805306368, 0, SuggestionResultType.REGION);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((PropertyTypesCarouselItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull PropertyTypesCarouselItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1168070261);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1168070261, i14, -1, "com.expedia.bookings.androidcommon.composer.PropertyTypesCarouselBlockComposer.Content (PropertyTypesCarouselBlockComposer.kt:23)");
        }
        Function0.m31516e(C76975c.m241308e(-1451921521, true, new C101041(modifier, block, onAction), interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
