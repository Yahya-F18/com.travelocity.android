package androidx.compose.p019ui.modifier;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: ModifierLocalModifierNode.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0090\u0002¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0090\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0010\u001a\u00020\u000f2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0090\u0002¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/modifier/a;", "Landroidx/compose/ui/modifier/f;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", ModuleResponse.JSON_PROPERTY_ELEMENT, "<init>", "(Landroidx/compose/ui/modifier/ModifierLocalProvider;)V", "T", "Landroidx/compose/ui/modifier/c;", Element.JSON_PROPERTY_KEY, "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/modifier/c;Ljava/lang/Object;)V", "b", "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/modifier/c;)Z", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "getElement", "()Landroidx/compose/ui/modifier/ModifierLocalProvider;", "d", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.modifier.a */
/* loaded from: classes.dex */
public final class C3356a extends AbstractC3361f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public ModifierLocalProvider<?> element;

    public C3356a(@NotNull ModifierLocalProvider<?> modifierLocalProvider) {
        super(null);
        this.element = modifierLocalProvider;
    }

    @Override // androidx.compose.p019ui.modifier.AbstractC3361f
    /* renamed from: a */
    public boolean mo14168a(@NotNull AbstractC3358c<?> key) {
        return key == this.element.getKey();
    }

    @Override // androidx.compose.p019ui.modifier.AbstractC3361f
    /* renamed from: b */
    public <T> T mo14169b(@NotNull AbstractC3358c<T> key) {
        if (!(key == this.element.getKey())) {
            C56809a.m177183b("Check failed.");
        }
        return (T) this.element.getValue();
    }

    @Override // androidx.compose.p019ui.modifier.AbstractC3361f
    /* renamed from: c */
    public <T> void mo14170c(@NotNull AbstractC3358c<T> key, T value) {
        throw new IllegalStateException("Set is not allowed on a backwards compat provider");
    }

    /* renamed from: d */
    public final void m14171d(@NotNull ModifierLocalProvider<?> modifierLocalProvider) {
        this.element = modifierLocalProvider;
    }
}
