package ly1;

import a03.InterfaceC0078e;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p709wm.AddDestinationToWishlistMutation;
import p709wm.DeleteDestinationFromWishlistMutation;

/* compiled from: TravelGuidesWishlistViewModelFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001e\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lly1/a1;", "Landroidx/lifecycle/g1$c;", "La03/e;", "Lwm/b$b;", "Lcom/eg/shareduicomponents/destination/wishlist/viewmodel/DeleteDestinationMutation;", "deleteWishlistMutation", "Lwm/a$c;", "Lcom/eg/shareduicomponents/destination/wishlist/viewmodel/AddDestinationMutation;", "addWishlistMutation", "<init>", "(La03/e;La03/e;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "La03/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly1.a1 */
/* loaded from: classes18.dex */
public final class C45611a1 implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<DeleteDestinationFromWishlistMutation.Data> deleteWishlistMutation;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<AddDestinationToWishlistMutation.Data> addWishlistMutation;

    public C45611a1(@NotNull InterfaceC0078e<DeleteDestinationFromWishlistMutation.Data> deleteWishlistMutation, @NotNull InterfaceC0078e<AddDestinationToWishlistMutation.Data> addWishlistMutation) {
        Intrinsics.checkNotNullParameter(deleteWishlistMutation, "deleteWishlistMutation");
        Intrinsics.checkNotNullParameter(addWishlistMutation, "addWishlistMutation");
        this.deleteWishlistMutation = deleteWishlistMutation;
        this.addWishlistMutation = addWishlistMutation;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(C45670z0.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        return new C45670z0(this.deleteWishlistMutation, this.addWishlistMutation);
    }
}
