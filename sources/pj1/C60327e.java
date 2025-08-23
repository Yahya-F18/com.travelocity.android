package pj1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesPropertyContextInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: AddToCollectionViewModelFactory.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\u000f*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lpj1/e;", "Landroidx/lifecycle/g1$d;", "", "collectionId", "Lmd0/u40;", "context", "Lmd0/s7;", "affiliatesContext", "Lmd0/ze;", "propertyContextInput", "Ltz2/v;", "tracker", "<init>", "(Ljava/lang/String;Lmd0/u40;Lmd0/s7;Lmd0/ze;Ltz2/v;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Ljava/lang/String;", "getCollectionId", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/u40;", "getContext", "()Lmd0/u40;", "d", "Lmd0/s7;", "getAffiliatesContext", "()Lmd0/s7;", "e", "Lmd0/ze;", "getPropertyContextInput", "()Lmd0/ze;", PhoneLaunchActivity.TAG, "Ltz2/v;", "getTracker", "()Ltz2/v;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pj1.e */
/* loaded from: classes18.dex */
public final class C60327e extends C4095g1.d {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String collectionId;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesClientContextInput affiliatesContext;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesPropertyContextInput propertyContextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracker;

    public /* synthetic */ C60327e(String str, ContextInput contextInput, AffiliatesClientContextInput affiliatesClientContextInput, AffiliatesPropertyContextInput affiliatesPropertyContextInput, InterfaceC74590v interfaceC74590v, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, contextInput, affiliatesClientContextInput, affiliatesPropertyContextInput, interfaceC74590v);
    }

    @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C60326d(this.context, this.affiliatesContext, this.propertyContextInput, this.collectionId, this.tracker);
    }

    public C60327e(@NotNull String collectionId, @NotNull ContextInput context, @NotNull AffiliatesClientContextInput affiliatesContext, @NotNull AffiliatesPropertyContextInput propertyContextInput, @NotNull InterfaceC74590v tracker) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(affiliatesContext, "affiliatesContext");
        Intrinsics.checkNotNullParameter(propertyContextInput, "propertyContextInput");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.collectionId = collectionId;
        this.context = context;
        this.affiliatesContext = affiliatesContext;
        this.propertyContextInput = propertyContextInput;
        this.tracker = tracker;
    }
}
