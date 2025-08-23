package vx2;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p618te.DynamicCardActionFragment;
import p618te.VacQuickReplyItem;
import p618te.VirtualAgentControlActionableFragment;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u0010R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b\u001f\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b&\u0010\u0010¨\u0006'"}, m122960d2 = {"Lvx2/a;", "", "Landroid/content/Context;", "context", "Lte/e5;", "vacActionableFrag", "Lte/j0;", "dynamicCardActionFrag", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lte/z3;", "quickReplyItem", "webViewAppender", "<init>", "(Landroid/content/Context;Lte/e5;Lte/j0;Ljava/lang/String;Lte/z3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Lte/e5;", "e", "()Lte/e5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lte/j0;", "()Lte/j0;", "d", "Ljava/lang/String;", "Lte/z3;", "()Lte/z3;", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ActionSourceData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final VirtualAgentControlActionableFragment vacActionableFrag;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final DynamicCardActionFragment dynamicCardActionFrag;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final VacQuickReplyItem quickReplyItem;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String webViewAppender;

    public ActionSourceData() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* renamed from: b, reason: from getter */
    public final DynamicCardActionFragment getDynamicCardActionFrag() {
        return this.dynamicCardActionFrag;
    }

    /* renamed from: c, reason: from getter */
    public final VacQuickReplyItem getQuickReplyItem() {
        return this.quickReplyItem;
    }

    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: e, reason: from getter */
    public final VirtualAgentControlActionableFragment getVacActionableFrag() {
        return this.vacActionableFrag;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionSourceData)) {
            return false;
        }
        ActionSourceData actionSourceData = (ActionSourceData) other;
        return Intrinsics.m123810e(this.context, actionSourceData.context) && Intrinsics.m123810e(this.vacActionableFrag, actionSourceData.vacActionableFrag) && Intrinsics.m123810e(this.dynamicCardActionFrag, actionSourceData.dynamicCardActionFrag) && Intrinsics.m123810e(this.text, actionSourceData.text) && Intrinsics.m123810e(this.quickReplyItem, actionSourceData.quickReplyItem) && Intrinsics.m123810e(this.webViewAppender, actionSourceData.webViewAppender);
    }

    /* renamed from: f, reason: from getter */
    public final String getWebViewAppender() {
        return this.webViewAppender;
    }

    public int hashCode() {
        Context context = this.context;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        VirtualAgentControlActionableFragment virtualAgentControlActionableFragment = this.vacActionableFrag;
        int iHashCode2 = (iHashCode + (virtualAgentControlActionableFragment == null ? 0 : virtualAgentControlActionableFragment.hashCode())) * 31;
        DynamicCardActionFragment dynamicCardActionFragment = this.dynamicCardActionFrag;
        int iHashCode3 = (iHashCode2 + (dynamicCardActionFragment == null ? 0 : dynamicCardActionFragment.hashCode())) * 31;
        String str = this.text;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        VacQuickReplyItem vacQuickReplyItem = this.quickReplyItem;
        int iHashCode5 = (iHashCode4 + (vacQuickReplyItem == null ? 0 : vacQuickReplyItem.hashCode())) * 31;
        String str2 = this.webViewAppender;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActionSourceData(context=" + this.context + ", vacActionableFrag=" + this.vacActionableFrag + ", dynamicCardActionFrag=" + this.dynamicCardActionFrag + ", text=" + this.text + ", quickReplyItem=" + this.quickReplyItem + ", webViewAppender=" + this.webViewAppender + ")";
    }

    public ActionSourceData(Context context, VirtualAgentControlActionableFragment virtualAgentControlActionableFragment, DynamicCardActionFragment dynamicCardActionFragment, String str, VacQuickReplyItem vacQuickReplyItem, String str2) {
        this.context = context;
        this.vacActionableFrag = virtualAgentControlActionableFragment;
        this.dynamicCardActionFrag = dynamicCardActionFragment;
        this.text = str;
        this.quickReplyItem = vacQuickReplyItem;
        this.webViewAppender = str2;
    }

    public /* synthetic */ ActionSourceData(Context context, VirtualAgentControlActionableFragment virtualAgentControlActionableFragment, DynamicCardActionFragment dynamicCardActionFragment, String str, VacQuickReplyItem vacQuickReplyItem, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : context, (i14 & 2) != 0 ? null : virtualAgentControlActionableFragment, (i14 & 4) != 0 ? null : dynamicCardActionFragment, (i14 & 8) != 0 ? null : str, (i14 & 16) != 0 ? null : vacQuickReplyItem, (i14 & 32) != 0 ? null : str2);
    }
}
