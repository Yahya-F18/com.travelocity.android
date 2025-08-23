package com.expedia.flights.rateDetails.messagingcard;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.flights.rateDetails.template.Block;
import com.expedia.flights.rateDetails.template.BlockComposer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ComposeStateRetentionWrapper.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0002JN\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/ComposeStateRetentionWrapper;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "createCompose", "Landroidx/compose/ui/platform/ComposeView;", "setContent", "", "model", "Lcom/expedia/flights/rateDetails/template/Block;", "blockComposer", "Lcom/expedia/flights/rateDetails/template/BlockComposer;", "modifier", "Landroidx/compose/ui/Modifier;", "additionalContextArgs", "", "", "", "onAction", "Lkotlin/Function1;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ComposeStateRetentionWrapper extends FrameLayout {
    public static final int $stable = 0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComposeStateRetentionWrapper(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ComposeView createCompose() {
        removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        addView(composeView);
        return composeView;
    }

    public static /* synthetic */ void setContent$default(ComposeStateRetentionWrapper composeStateRetentionWrapper, Block block, BlockComposer blockComposer, Modifier modifier, Map map, Function1 function1, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            modifier = Modifier.INSTANCE;
        }
        Modifier modifier2 = modifier;
        if ((i14 & 8) != 0) {
            map = C41077t.m123590j();
        }
        Map map2 = map;
        if ((i14 & 16) != 0) {
            function1 = new Function1() { // from class: com.expedia.flights.rateDetails.messagingcard.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ComposeStateRetentionWrapper.setContent$lambda$1(obj2);
                }
            };
        }
        composeStateRetentionWrapper.setContent(block, blockComposer, modifier2, map2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContent$lambda$1(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    public final void setContent(@NotNull final Block model, final BlockComposer blockComposer, @NotNull final Modifier modifier, @NotNull final Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        ViewExtensionsKt.setVisibility(this, true);
        createCompose().setContent(C76975c.m241306c(937198711, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper.setContent.2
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
                    C3049b.m12472S(937198711, i14, -1, "com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper.setContent.<anonymous> (ComposeStateRetentionWrapper.kt:29)");
                }
                BlockComposer blockComposer2 = blockComposer;
                if (blockComposer2 != null) {
                    blockComposer2.BlockContent(model, modifier, additionalContextArgs, onAction, interfaceC3048a, 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComposeStateRetentionWrapper(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ComposeStateRetentionWrapper(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComposeStateRetentionWrapper(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
