package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: InspectableValue.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "d", "(Ljava/lang/String;)V", "name", "b", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "value", "Landroidx/compose/ui/platform/x2;", "Landroidx/compose/ui/platform/x2;", "()Landroidx/compose/ui/platform/x2;", "properties", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.r1 */
/* loaded from: classes.dex */
public final class C3523r1 {

    /* renamed from: a, reason: from kotlin metadata */
    public String name;

    /* renamed from: b, reason: from kotlin metadata */
    public Object value;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C3548x2 properties = new C3548x2();

    /* renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C3548x2 getProperties() {
        return this.properties;
    }

    /* renamed from: c, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    /* renamed from: d */
    public final void m15214d(String str) {
        this.name = str;
    }

    /* renamed from: e */
    public final void m15215e(Object obj) {
        this.value = obj;
    }
}
