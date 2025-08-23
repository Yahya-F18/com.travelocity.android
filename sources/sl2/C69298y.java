package sl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingButton;
import p214em.ShoppingProductContentSectionGroupContainer;
import p214em.ShoppingProductContentSectionGroupContent;
import p214em.ShoppingProductContentSheetTabsContent;

/* compiled from: ShoppingProductContentExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lem/z1$a;", "Lem/r2;", "b", "(Lem/z1$a;)Lem/r2;", "Lem/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lem/z1$a;)Lem/l0;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl2.y */
/* loaded from: classes2.dex */
public final class C69298y {
    /* renamed from: a */
    public static final ShoppingButton m216509a(@NotNull ShoppingProductContentSectionGroupContainer.Content content) {
        Intrinsics.checkNotNullParameter(content, "<this>");
        ShoppingProductContentSectionGroupContent.OnShoppingButton onShoppingButton = content.getShoppingProductContentSectionGroupContent().getOnShoppingButton();
        if (onShoppingButton != null) {
            return onShoppingButton.getShoppingButton();
        }
        return null;
    }

    /* renamed from: b */
    public static final ShoppingProductContentSheetTabsContent m216510b(@NotNull ShoppingProductContentSectionGroupContainer.Content content) {
        Intrinsics.checkNotNullParameter(content, "<this>");
        ShoppingProductContentSectionGroupContent.OnShoppingProductContentSheetTabsContent onShoppingProductContentSheetTabsContent = content.getShoppingProductContentSectionGroupContent().getOnShoppingProductContentSheetTabsContent();
        if (onShoppingProductContentSheetTabsContent != null) {
            return onShoppingProductContentSheetTabsContent.getShoppingProductContentSheetTabsContent();
        }
        return null;
    }
}
