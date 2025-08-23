package e43;

import com.expedia.android.design.component.dialog.ContentType;
import com.expedia.android.design.component.dialog.DialogButton;
import com.expedia.android.design.component.dialog.DialogButtonOrientation;
import com.expedia.android.design.component.dialog.DialogButtonStructure;
import com.expedia.android.design.component.dialog.DialogButtonStyle;
import com.expedia.android.design.component.dialog.DialogContent;
import com.expedia.android.design.component.dialog.UDSGridDialogViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: PriceGridTableAdditionalInfoDialogViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR&\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\u001dR&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Le43/i;", "Lcom/expedia/android/design/component/dialog/UDSGridDialogViewModel;", "", "primary", "", "Lkotlin/Pair;", "enrichedGridSecondaries", "closeLabel", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "getButtonStructure", "()Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "buttonStructure", "Lvt3/b;", "", "d", "Lvt3/b;", "getDismissSubject", "()Lvt3/b;", "dismissSubject", "e", "getImageUrl", "()Ljava/lang/String;", "imageUrl", "Lcom/expedia/android/design/component/dialog/DialogContent;", "getDialogGridContent", "()Ljava/util/List;", "dialogGridContent", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e43.i */
/* loaded from: classes3.dex */
public final class C23960i implements UDSGridDialogViewModel {

    /* renamed from: a, reason: from kotlin metadata */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<String, String>> enrichedGridSecondaries;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final DialogButtonStructure buttonStructure;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C78332b<Unit> dismissSubject;

    /* renamed from: e, reason: from kotlin metadata */
    public final String imageUrl;

    public C23960i(String str, @NotNull List<Pair<String, String>> enrichedGridSecondaries, @NotNull String closeLabel) {
        Intrinsics.checkNotNullParameter(enrichedGridSecondaries, "enrichedGridSecondaries");
        Intrinsics.checkNotNullParameter(closeLabel, "closeLabel");
        this.primary = str;
        this.enrichedGridSecondaries = enrichedGridSecondaries;
        this.buttonStructure = new DialogButtonStructure(DialogButtonOrientation.HORIZONTAL, C41062e.m123518e(new DialogButton(DialogButtonStyle.TERTIARY, closeLabel, null, new Function0() { // from class: e43.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23960i.m70452b(this.f84166d);
            }
        }, 4, null)));
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dismissSubject = c78332bM246056c;
    }

    /* renamed from: b */
    public static final Unit m70452b(C23960i c23960i) {
        C78332b<Unit> dismissSubject = c23960i.getDismissSubject();
        Unit unit = Unit.f159932a;
        dismissSubject.onNext(unit);
        return unit;
    }

    @Override // com.expedia.android.design.component.dialog.UDSGridDialogViewModel
    @NotNull
    public DialogButtonStructure getButtonStructure() {
        return this.buttonStructure;
    }

    @Override // com.expedia.android.design.component.dialog.UDSGridDialogViewModel
    @NotNull
    public List<Pair<DialogContent, DialogContent>> getDialogGridContent() {
        ArrayList arrayList = new ArrayList();
        String str = this.primary;
        if (str != null) {
            ContentType contentType = ContentType.TITLE;
            arrayList.add(TuplesKt.m122991a(new DialogContent(contentType, str, false, 4, null), new DialogContent(contentType, "", false, 4, null)));
        }
        Iterator<T> it = this.enrichedGridSecondaries.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ContentType contentType2 = ContentType.PLAIN;
            arrayList.add(TuplesKt.m122991a(new DialogContent(contentType2, (String) pair.m122970e(), false, 4, null), new DialogContent(contentType2, (String) pair.m122971f(), false, 4, null)));
        }
        return arrayList;
    }

    @Override // com.expedia.android.design.component.dialog.UDSGridDialogViewModel
    @NotNull
    public C78332b<Unit> getDismissSubject() {
        return this.dismissSubject;
    }

    @Override // com.expedia.android.design.component.dialog.UDSGridDialogViewModel
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.expedia.android.design.component.dialog.UDSGridDialogViewModel
    public void onDialogCancelled() {
        UDSGridDialogViewModel.DefaultImpls.onDialogCancelled(this);
    }
}
