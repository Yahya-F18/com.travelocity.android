package p003a1;

import android.graphics.Rect;
import android.view.View;
import android.view.autofill.AutofillManager;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;

/* compiled from: AndroidAutofill.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"La1/a;", "La1/d;", "Landroid/view/View;", "view", "La1/i;", "autofillTree", "<init>", "(Landroid/view/View;La1/i;)V", "La1/h;", "autofillNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La1/h;)V", "b", "Landroid/view/View;", "e", "()Landroid/view/View;", "La1/i;", "d", "()La1/i;", "Landroid/view/autofill/AutofillManager;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/view/autofill/AutofillManager;", "()Landroid/view/autofill/AutofillManager;", "autofillManager", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a1.a */
/* loaded from: classes.dex */
public final class C0092a implements InterfaceC0095d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0100i autofillTree;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AutofillManager autofillManager;

    public C0092a(@NotNull View view, @NotNull C0100i c0100i) {
        this.view = view;
        this.autofillTree = c0100i;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.autofillManager = autofillManager;
        view.setImportantForAutofill(1);
    }

    @Override // p003a1.InterfaceC0095d
    /* renamed from: a */
    public void mo257a(@NotNull C0099h autofillNode) {
        C21063i boundingBox = autofillNode.getBoundingBox();
        if (boundingBox == null) {
            throw new IllegalStateException("requestAutofill called before onChildPositioned()");
        }
        this.autofillManager.notifyViewEntered(this.view, autofillNode.getId(), new Rect(Math.round(boundingBox.m61930o()), Math.round(boundingBox.m61933r()), Math.round(boundingBox.m61931p()), Math.round(boundingBox.m61924i())));
    }

    @Override // p003a1.InterfaceC0095d
    /* renamed from: b */
    public void mo258b(@NotNull C0099h autofillNode) {
        this.autofillManager.notifyViewExited(this.view, autofillNode.getId());
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AutofillManager getAutofillManager() {
        return this.autofillManager;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final C0100i getAutofillTree() {
        return this.autofillTree;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final View getView() {
        return this.view;
    }
}
