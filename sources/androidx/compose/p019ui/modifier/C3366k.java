package androidx.compose.p019ui.modifier;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: ModifierLocalModifierNode.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00028\u0000H\u0090\u0002¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0090\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u000e\u001a\u00020\r2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0090\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R/\u0010\u0007\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/modifier/k;", "Landroidx/compose/ui/modifier/f;", "Landroidx/compose/ui/modifier/c;", Element.JSON_PROPERTY_KEY, "<init>", "(Landroidx/compose/ui/modifier/c;)V", "T", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/modifier/c;Ljava/lang/Object;)V", "b", "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/modifier/c;)Z", "Landroidx/compose/ui/modifier/c;", "", "<set-?>", "Ln0/i1;", "d", "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.modifier.k */
/* loaded from: classes.dex */
public final class C3366k extends AbstractC3361f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3358c<?> key;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 value;

    public C3366k(@NotNull AbstractC3358c<?> abstractC3358c) {
        super(null);
        this.key = abstractC3358c;
        this.value = C53513x2.m167685f(null, null, 2, null);
    }

    @Override // androidx.compose.p019ui.modifier.AbstractC3361f
    /* renamed from: a */
    public boolean mo14168a(@NotNull AbstractC3358c<?> key) {
        return key == this.key;
    }

    @Override // androidx.compose.p019ui.modifier.AbstractC3361f
    /* renamed from: b */
    public <T> T mo14169b(@NotNull AbstractC3358c<T> key) {
        if (!(key == this.key)) {
            C56809a.m177183b("Check failed.");
        }
        T t14 = (T) m14185d();
        if (t14 == null) {
            return null;
        }
        return t14;
    }

    @Override // androidx.compose.p019ui.modifier.AbstractC3361f
    /* renamed from: c */
    public <T> void mo14170c(@NotNull AbstractC3358c<T> key, T value) {
        if (!(key == this.key)) {
            C56809a.m177183b("Check failed.");
        }
        m14186e(value);
    }

    /* renamed from: d */
    public final Object m14185d() {
        return this.value.getValue();
    }

    /* renamed from: e */
    public final void m14186e(Object obj) {
        this.value.setValue(obj);
    }
}
