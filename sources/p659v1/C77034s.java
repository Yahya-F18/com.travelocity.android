package p659v1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SemanticsProperties.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lkotlin/Function;", "", "T", "Lv1/a;", "parentValue", "childValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv1/a;Lv1/a;)Lv1/a;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* renamed from: v1.s */
/* loaded from: classes.dex */
public final class C77034s extends Lambda implements Function2<AccessibilityAction<Function<? extends Boolean>>, AccessibilityAction<Function<? extends Boolean>>, AccessibilityAction<Function<? extends Boolean>>> {

    /* renamed from: d */
    public static final C77034s f312930d = new C77034s();

    public C77034s() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AccessibilityAction<Function<? extends Boolean>> invoke(AccessibilityAction<Function<? extends Boolean>> accessibilityAction, @NotNull AccessibilityAction<Function<? extends Boolean>> accessibilityAction2) {
        String label;
        Function functionM241403a;
        if (accessibilityAction == null || (label = accessibilityAction.getLabel()) == null) {
            label = accessibilityAction2.getLabel();
        }
        if (accessibilityAction == null || (functionM241403a = accessibilityAction.m241403a()) == null) {
            functionM241403a = accessibilityAction2.m241403a();
        }
        return new AccessibilityAction<>(label, functionM241403a);
    }
}
