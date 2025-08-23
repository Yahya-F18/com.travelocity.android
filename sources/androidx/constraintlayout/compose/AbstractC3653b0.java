package androidx.constraintlayout.compose;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b!\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010 R\u0016\u0010\"\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001e¨\u0006#"}, m122960d2 = {"Landroidx/constraintlayout/compose/b0;", "Landroidx/constraintlayout/compose/j0;", "Ln0/i1;", "", "needsUpdate", "", "j", "(Ln0/i1;)V", "", "i", "()Ljava/lang/String;", "", "h", "()I", "e", "information", "b", "(Ljava/lang/String;)V", "Landroidx/constraintlayout/compose/i0;", PhoneLaunchActivity.TAG, "()Landroidx/constraintlayout/compose/i0;", "d", "I", "forcedWidth", "forcedHeight", "Ln0/i1;", "updateFlag", "g", "Landroidx/constraintlayout/compose/i0;", "layoutInformationMode", "Ljava/lang/String;", "layoutInformation", "J", "last", "currentContent", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
@PublishedApi
/* renamed from: androidx.constraintlayout.compose.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC3653b0 implements InterfaceC3669j0 {

    /* renamed from: d, reason: from kotlin metadata */
    public int forcedWidth;

    /* renamed from: e, reason: from kotlin metadata */
    public int forcedHeight;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC53449i1<Long> updateFlag;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public EnumC3667i0 layoutInformationMode;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String layoutInformation;

    /* renamed from: i, reason: from kotlin metadata */
    public long last;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public String currentContent;

    @Override // androidx.constraintlayout.compose.InterfaceC3669j0
    /* renamed from: b */
    public void mo15616b(@NotNull String information) {
        Intrinsics.checkNotNullParameter(information, "information");
        this.last = System.nanoTime();
        this.layoutInformation = information;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3669j0
    /* renamed from: e, reason: from getter */
    public int getForcedHeight() {
        return this.forcedHeight;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3669j0
    @NotNull
    /* renamed from: f, reason: from getter */
    public EnumC3667i0 getLayoutInformationMode() {
        return this.layoutInformationMode;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3669j0
    /* renamed from: h, reason: from getter */
    public int getForcedWidth() {
        return this.forcedWidth;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getCurrentContent() {
        return this.currentContent;
    }

    /* renamed from: j */
    public final void m15621j(@NotNull InterfaceC53449i1<Long> needsUpdate) {
        Intrinsics.checkNotNullParameter(needsUpdate, "needsUpdate");
        this.updateFlag = needsUpdate;
    }
}
