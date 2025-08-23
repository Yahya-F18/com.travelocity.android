package e43;

import com.expedia.android.design.component.dialog.ContentType;
import com.expedia.android.design.component.dialog.DialogButton;
import com.expedia.android.design.component.dialog.DialogButtonOrientation;
import com.expedia.android.design.component.dialog.DialogButtonStructure;
import com.expedia.android.design.component.dialog.DialogButtonStyle;
import com.expedia.android.design.component.dialog.DialogContent;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: PriceTableAdditionalInfoDialogViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Le43/n;", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "", "primary", "", "enrichedSecondaries", "closeLabel", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "getButtonStructure", "()Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "buttonStructure", "Lvt3/b;", "", "d", "Lvt3/b;", "getDismissSubject", "()Lvt3/b;", "dismissSubject", "e", "getImageUrl", "()Ljava/lang/String;", "imageUrl", "Lcom/expedia/android/design/component/dialog/DialogContent;", "getDialogContent", "()Ljava/util/List;", "dialogContent", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e43.n */
/* loaded from: classes3.dex */
public final class C23970n implements UDSDialogViewModel {

    /* renamed from: a, reason: from kotlin metadata */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<String> enrichedSecondaries;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final DialogButtonStructure buttonStructure;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C78332b<Unit> dismissSubject;

    /* renamed from: e, reason: from kotlin metadata */
    public final String imageUrl;

    public C23970n(String str, @NotNull List<String> enrichedSecondaries, @NotNull String closeLabel) {
        Intrinsics.checkNotNullParameter(enrichedSecondaries, "enrichedSecondaries");
        Intrinsics.checkNotNullParameter(closeLabel, "closeLabel");
        this.primary = str;
        this.enrichedSecondaries = enrichedSecondaries;
        this.buttonStructure = new DialogButtonStructure(DialogButtonOrientation.HORIZONTAL, C41062e.m123518e(new DialogButton(DialogButtonStyle.TERTIARY, closeLabel, null, new Function0() { // from class: e43.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23970n.m70470b(this.f84195d);
            }
        }, 4, null)));
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dismissSubject = c78332bM246056c;
    }

    /* renamed from: b */
    public static final Unit m70470b(C23970n c23970n) {
        C78332b<Unit> dismissSubject = c23970n.getDismissSubject();
        Unit unit = Unit.f159932a;
        dismissSubject.onNext(unit);
        return unit;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public DialogButtonStructure getButtonStructure() {
        return this.buttonStructure;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public List<DialogContent> getDialogContent() {
        ArrayList arrayList = new ArrayList();
        String str = this.primary;
        if (str != null) {
            arrayList.add(new DialogContent(ContentType.TITLE, str, false, 4, null));
        }
        Iterator<T> it = this.enrichedSecondaries.iterator();
        while (it.hasNext()) {
            arrayList.add(new DialogContent(ContentType.PLAIN, (String) it.next(), false, 4, null));
        }
        return arrayList;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public C78332b<Unit> getDismissSubject() {
        return this.dismissSubject;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public void onDialogCancelled() {
        UDSDialogViewModel.DefaultImpls.onDialogCancelled(this);
    }
}
