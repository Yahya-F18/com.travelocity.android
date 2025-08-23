package xs1;

import a03.InterfaceC0078e;
import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md.ManageSocialConnectionsMutation;
import md0.ContextInput;
import md0.SocialConnectionsClientContextInput;
import md0.SocialConnectionsManageConnectionRequestInput;
import md0.ti3;
import org.jetbrains.annotations.NotNull;
import p473od.SocialConnectionsHubAcceptedSection;
import p473od.SocialConnectionsHubPendingSection;
import p473od.SocialConnectionsHubPotentialSection;
import p473od.SocialConnectionsHubSentSection;
import p473od.SocialConnectionsHubSuccessResponse;
import p473od.SocialConnectionsManageConnectionSuccessResponse;
import uz2.AbstractC76863d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: OneGraphConnectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u000389:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00102\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u00102\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e¢\u0006\u0004\b!\u0010\u0018J\u000f\u0010\"\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\"\u0010#R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R(\u00100\u001a\b\u0012\u0004\u0012\u00020%0)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00103\u001a\b\u0012\u0004\u0012\u0002010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010'R(\u00107\u001a\b\u0012\u0004\u0012\u0002010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010+\u001a\u0004\b5\u0010-\"\u0004\b6\u0010/¨\u0006;"}, m122960d2 = {"Lxs1/d0;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "token", "Lmd0/ti3;", "type", "La03/e;", "Lmd/c$b;", "mutationVM", "Lmd0/u40;", "context", "Lmd0/zh3;", "clientContext", "Lkotlin/Function0;", "", "onSuccess", "r3", "(Ljava/lang/String;Lmd0/ti3;La03/e;Lmd0/u40;Lmd0/zh3;Lkotlin/jvm/functions/Function0;)V", "", "Lod/w1$c;", "data", "u3", "(Ljava/util/List;)V", "Lxs1/d0$a;", "manageSocialData", "section", "v3", "(Lxs1/d0$a;Lod/w1$c;)V", "", "Lod/j1$g;", "it", "t3", "s3", "()Lxs1/d0$a;", "Law3/e0;", "Lxs1/d0$c;", "d", "Law3/e0;", "_socialConnections", "Law3/s0;", "e", "Law3/s0;", "p3", "()Law3/s0;", "setSocialResult", "(Law3/s0;)V", "socialResult", "Lxs1/d0$b;", PhoneLaunchActivity.TAG, "_socialConnectionsToastMessage", "g", "q3", "setSocialResultToastMessage", "socialResultToastMessage", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xs1.d0 */
/* loaded from: classes18.dex */
public final class C83909d0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<ManageSocialCollectionData> _socialConnections;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<ManageSocialCollectionData> socialResult;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<ManageSectionToast> _socialConnectionsToastMessage;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<ManageSectionToast> socialResultToastMessage;

    /* compiled from: OneGraphConnectionViewModel.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010,\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lxs1/d0$a;", "", "Lod/n;", "socialConnectionsHubAcceptedSection", "Lod/z;", "socialConnectionsHubPendingSection", "Lod/o0;", "socialConnectionsHubPotentialSection", "Lod/z0;", "socialConnectionsHubSentSection", "", "size", "<init>", "(Lod/n;Lod/z;Lod/o0;Lod/z0;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod/n;", "b", "()Lod/n;", "g", "(Lod/n;)V", "Lod/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lod/z;", "h", "(Lod/z;)V", "Lod/o0;", "d", "()Lod/o0;", "i", "(Lod/o0;)V", "Lod/z0;", "e", "()Lod/z0;", "j", "(Lod/z0;)V", "I", PhoneLaunchActivity.TAG, "(I)V", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xs1.d0$a, reason: from toString */
    public static final /* data */ class ManageSectionItems {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public SocialConnectionsHubPendingSection socialConnectionsHubPendingSection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public SocialConnectionsHubSentSection socialConnectionsHubSentSection;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public int size;

        public ManageSectionItems() {
            this(null, null, null, null, 0, 31, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* renamed from: b, reason: from getter */
        public final SocialConnectionsHubAcceptedSection getSocialConnectionsHubAcceptedSection() {
            return this.socialConnectionsHubAcceptedSection;
        }

        /* renamed from: c, reason: from getter */
        public final SocialConnectionsHubPendingSection getSocialConnectionsHubPendingSection() {
            return this.socialConnectionsHubPendingSection;
        }

        /* renamed from: d, reason: from getter */
        public final SocialConnectionsHubPotentialSection getSocialConnectionsHubPotentialSection() {
            return this.socialConnectionsHubPotentialSection;
        }

        /* renamed from: e, reason: from getter */
        public final SocialConnectionsHubSentSection getSocialConnectionsHubSentSection() {
            return this.socialConnectionsHubSentSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageSectionItems)) {
                return false;
            }
            ManageSectionItems manageSectionItems = (ManageSectionItems) other;
            return Intrinsics.m123810e(this.socialConnectionsHubAcceptedSection, manageSectionItems.socialConnectionsHubAcceptedSection) && Intrinsics.m123810e(this.socialConnectionsHubPendingSection, manageSectionItems.socialConnectionsHubPendingSection) && Intrinsics.m123810e(this.socialConnectionsHubPotentialSection, manageSectionItems.socialConnectionsHubPotentialSection) && Intrinsics.m123810e(this.socialConnectionsHubSentSection, manageSectionItems.socialConnectionsHubSentSection) && this.size == manageSectionItems.size;
        }

        /* renamed from: f */
        public final void m264139f(int i14) {
            this.size = i14;
        }

        /* renamed from: g */
        public final void m264140g(SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection) {
            this.socialConnectionsHubAcceptedSection = socialConnectionsHubAcceptedSection;
        }

        /* renamed from: h */
        public final void m264141h(SocialConnectionsHubPendingSection socialConnectionsHubPendingSection) {
            this.socialConnectionsHubPendingSection = socialConnectionsHubPendingSection;
        }

        public int hashCode() {
            SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection = this.socialConnectionsHubAcceptedSection;
            int iHashCode = (socialConnectionsHubAcceptedSection == null ? 0 : socialConnectionsHubAcceptedSection.hashCode()) * 31;
            SocialConnectionsHubPendingSection socialConnectionsHubPendingSection = this.socialConnectionsHubPendingSection;
            int iHashCode2 = (iHashCode + (socialConnectionsHubPendingSection == null ? 0 : socialConnectionsHubPendingSection.hashCode())) * 31;
            SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection = this.socialConnectionsHubPotentialSection;
            int iHashCode3 = (iHashCode2 + (socialConnectionsHubPotentialSection == null ? 0 : socialConnectionsHubPotentialSection.hashCode())) * 31;
            SocialConnectionsHubSentSection socialConnectionsHubSentSection = this.socialConnectionsHubSentSection;
            return ((iHashCode3 + (socialConnectionsHubSentSection != null ? socialConnectionsHubSentSection.hashCode() : 0)) * 31) + Integer.hashCode(this.size);
        }

        /* renamed from: i */
        public final void m264142i(SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection) {
            this.socialConnectionsHubPotentialSection = socialConnectionsHubPotentialSection;
        }

        /* renamed from: j */
        public final void m264143j(SocialConnectionsHubSentSection socialConnectionsHubSentSection) {
            this.socialConnectionsHubSentSection = socialConnectionsHubSentSection;
        }

        @NotNull
        public String toString() {
            return "ManageSectionItems(socialConnectionsHubAcceptedSection=" + this.socialConnectionsHubAcceptedSection + ", socialConnectionsHubPendingSection=" + this.socialConnectionsHubPendingSection + ", socialConnectionsHubPotentialSection=" + this.socialConnectionsHubPotentialSection + ", socialConnectionsHubSentSection=" + this.socialConnectionsHubSentSection + ", size=" + this.size + ")";
        }

        public ManageSectionItems(SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection, SocialConnectionsHubPendingSection socialConnectionsHubPendingSection, SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection, SocialConnectionsHubSentSection socialConnectionsHubSentSection, int i14) {
            this.socialConnectionsHubAcceptedSection = socialConnectionsHubAcceptedSection;
            this.socialConnectionsHubPendingSection = socialConnectionsHubPendingSection;
            this.socialConnectionsHubPotentialSection = socialConnectionsHubPotentialSection;
            this.socialConnectionsHubSentSection = socialConnectionsHubSentSection;
            this.size = i14;
        }

        public /* synthetic */ ManageSectionItems(SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection, SocialConnectionsHubPendingSection socialConnectionsHubPendingSection, SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection, SocialConnectionsHubSentSection socialConnectionsHubSentSection, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this((i15 & 1) != 0 ? null : socialConnectionsHubAcceptedSection, (i15 & 2) != 0 ? null : socialConnectionsHubPendingSection, (i15 & 4) != 0 ? null : socialConnectionsHubPotentialSection, (i15 & 8) != 0 ? null : socialConnectionsHubSentSection, (i15 & 16) != 0 ? 0 : i14);
        }
    }

    /* compiled from: OneGraphConnectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lxs1/d0$b;", "", "", "toastMessage", "", "showToast", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "setToastMessage", "(Ljava/lang/String;)V", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)V", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xs1.d0$b, reason: from toString */
    public static final /* data */ class ManageSectionToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public String toastMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public boolean showToast;

        /* JADX WARN: Multi-variable type inference failed */
        public ManageSectionToast() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final boolean getShowToast() {
            return this.showToast;
        }

        /* renamed from: b, reason: from getter */
        public final String getToastMessage() {
            return this.toastMessage;
        }

        /* renamed from: c */
        public final void m264146c(boolean z14) {
            this.showToast = z14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageSectionToast)) {
                return false;
            }
            ManageSectionToast manageSectionToast = (ManageSectionToast) other;
            return Intrinsics.m123810e(this.toastMessage, manageSectionToast.toastMessage) && this.showToast == manageSectionToast.showToast;
        }

        public int hashCode() {
            String str = this.toastMessage;
            return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.showToast);
        }

        @NotNull
        public String toString() {
            return "ManageSectionToast(toastMessage=" + this.toastMessage + ", showToast=" + this.showToast + ")";
        }

        public ManageSectionToast(String str, boolean z14) {
            this.toastMessage = str;
            this.showToast = z14;
        }

        public /* synthetic */ ManageSectionToast(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? false : z14);
        }
    }

    /* compiled from: OneGraphConnectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lxs1/d0$c;", "", "Lmd/c$b;", ReqResponseLog.KEY_RESPONSE, "Lxs1/d0$a;", "list", "<init>", "(Lmd/c$b;Lxs1/d0$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd/c$b;Lxs1/d0$a;)Lxs1/d0$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd/c$b;", "getResponse", "()Lmd/c$b;", "setResponse", "(Lmd/c$b;)V", "b", "Lxs1/d0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxs1/d0$a;", "setList", "(Lxs1/d0$a;)V", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xs1.d0$c, reason: from toString */
    public static final /* data */ class ManageSocialCollectionData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public ManageSocialConnectionsMutation.Data response;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public ManageSectionItems list;

        /* JADX WARN: Multi-variable type inference failed */
        public ManageSocialCollectionData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* renamed from: b */
        public static /* synthetic */ ManageSocialCollectionData m264147b(ManageSocialCollectionData manageSocialCollectionData, ManageSocialConnectionsMutation.Data data, ManageSectionItems manageSectionItems, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                data = manageSocialCollectionData.response;
            }
            if ((i14 & 2) != 0) {
                manageSectionItems = manageSocialCollectionData.list;
            }
            return manageSocialCollectionData.m264148a(data, manageSectionItems);
        }

        @NotNull
        /* renamed from: a */
        public final ManageSocialCollectionData m264148a(ManageSocialConnectionsMutation.Data response, ManageSectionItems list) {
            return new ManageSocialCollectionData(response, list);
        }

        /* renamed from: c, reason: from getter */
        public final ManageSectionItems getList() {
            return this.list;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageSocialCollectionData)) {
                return false;
            }
            ManageSocialCollectionData manageSocialCollectionData = (ManageSocialCollectionData) other;
            return Intrinsics.m123810e(this.response, manageSocialCollectionData.response) && Intrinsics.m123810e(this.list, manageSocialCollectionData.list);
        }

        public int hashCode() {
            ManageSocialConnectionsMutation.Data data = this.response;
            int iHashCode = (data == null ? 0 : data.hashCode()) * 31;
            ManageSectionItems manageSectionItems = this.list;
            return iHashCode + (manageSectionItems != null ? manageSectionItems.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ManageSocialCollectionData(response=" + this.response + ", list=" + this.list + ")";
        }

        public ManageSocialCollectionData(ManageSocialConnectionsMutation.Data data, ManageSectionItems manageSectionItems) {
            this.response = data;
            this.list = manageSectionItems;
        }

        public /* synthetic */ ManageSocialCollectionData(ManageSocialConnectionsMutation.Data data, ManageSectionItems manageSectionItems, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : data, (i14 & 2) != 0 ? null : manageSectionItems);
        }
    }

    /* compiled from: OneGraphConnectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphConnectionViewModel$handleManageConnection$1", m123675f = "OneGraphConnectionViewModel.kt", m123676l = {68}, m123677m = "invokeSuspend")
    /* renamed from: xs1.d0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f346182d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0078e<ManageSocialConnectionsMutation.Data> f346183e;

        /* renamed from: f */
        public final /* synthetic */ C83909d0 f346184f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f346185g;

        /* compiled from: OneGraphConnectionViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xs1.d0$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C83909d0 f346186d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f346187e;

            public a(C83909d0 c83909d0, Function0<Unit> function0) {
                this.f346186d = c83909d0;
                this.f346187e = function0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ManageSocialConnectionsMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                String text;
                ManageSocialConnectionsMutation.ManageSocialConnections manageSocialConnections;
                SocialConnectionsManageConnectionSuccessResponse socialConnectionsManageConnectionSuccessResponse;
                SocialConnectionsManageConnectionSuccessResponse.Action action;
                SocialConnectionsManageConnectionSuccessResponse.Toast toast;
                ManageSocialConnectionsMutation.ManageSocialConnections manageSocialConnections2;
                SocialConnectionsManageConnectionSuccessResponse socialConnectionsManageConnectionSuccessResponse2;
                List<SocialConnectionsManageConnectionSuccessResponse.UpdatedSection> listM178858b;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    ManageSocialConnectionsMutation.Data data = (ManageSocialConnectionsMutation.Data) success.mo240752a();
                    if (data != null && (manageSocialConnections2 = data.getManageSocialConnections()) != null && (socialConnectionsManageConnectionSuccessResponse2 = manageSocialConnections2.getSocialConnectionsManageConnectionSuccessResponse()) != null && (listM178858b = socialConnectionsManageConnectionSuccessResponse2.m178858b()) != null) {
                        this.f346186d.m264132u3(CollectionsKt.m123358t1(listM178858b));
                    }
                    InterfaceC5597e0 interfaceC5597e0 = this.f346186d._socialConnectionsToastMessage;
                    ManageSocialConnectionsMutation.Data data2 = (ManageSocialConnectionsMutation.Data) success.mo240752a();
                    if (data2 == null || (manageSocialConnections = data2.getManageSocialConnections()) == null || (socialConnectionsManageConnectionSuccessResponse = manageSocialConnections.getSocialConnectionsManageConnectionSuccessResponse()) == null || (action = socialConnectionsManageConnectionSuccessResponse.getAction()) == null || (toast = action.getToast()) == null || (text = toast.getText()) == null) {
                        text = "";
                    }
                    interfaceC5597e0.setValue(new ManageSectionToast(text, true));
                    this.f346187e.invoke();
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC0078e<ManageSocialConnectionsMutation.Data> interfaceC0078e, C83909d0 c83909d0, Function0<Unit> function0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f346183e = interfaceC0078e;
            this.f346184f = c83909d0;
            this.f346185g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f346183e, this.f346184f, this.f346185g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f346182d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 state = this.f346183e.getState();
                a aVar = new a(this.f346184f, this.f346185g);
                this.f346182d = 1;
                if (state.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C83909d0() {
        int i14 = 3;
        InterfaceC5597e0<ManageSocialCollectionData> interfaceC5597e0M25784a = C5629u0.m25784a(new ManageSocialCollectionData(null, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0));
        this._socialConnections = interfaceC5597e0M25784a;
        this.socialResult = interfaceC5597e0M25784a;
        InterfaceC5597e0<ManageSectionToast> interfaceC5597e0M25784a2 = C5629u0.m25784a(new ManageSectionToast(0 == true ? 1 : 0, false, i14, 0 == true ? 1 : 0));
        this._socialConnectionsToastMessage = interfaceC5597e0M25784a2;
        this.socialResultToastMessage = interfaceC5597e0M25784a2;
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<ManageSocialCollectionData> m264127p3() {
        return this.socialResult;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5625s0<ManageSectionToast> m264128q3() {
        return this.socialResultToastMessage;
    }

    /* renamed from: r3 */
    public final void m264129r3(@NotNull String token, @NotNull ti3 type, @NotNull InterfaceC0078e<ManageSocialConnectionsMutation.Data> mutationVM, @NotNull ContextInput context, @NotNull SocialConnectionsClientContextInput clientContext, @NotNull Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mutationVM, "mutationVM");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        InterfaceC0078e.a.m222a(mutationVM, new ManageSocialConnectionsMutation(context, clientContext, new SocialConnectionsManageConnectionRequestInput(type, token)), null, 2, null);
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new d(mutationVM, this, onSuccess, null), 3, null);
    }

    /* renamed from: s3 */
    public final ManageSectionItems m264130s3() {
        ManageSectionItems list = this.socialResult.getValue().getList();
        SocialConnectionsHubSentSection socialConnectionsHubSentSection = list != null ? list.getSocialConnectionsHubSentSection() : null;
        ManageSectionItems list2 = this.socialResult.getValue().getList();
        SocialConnectionsHubPendingSection socialConnectionsHubPendingSection = list2 != null ? list2.getSocialConnectionsHubPendingSection() : null;
        ManageSectionItems list3 = this.socialResult.getValue().getList();
        SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection = list3 != null ? list3.getSocialConnectionsHubAcceptedSection() : null;
        ManageSectionItems list4 = this.socialResult.getValue().getList();
        return new ManageSectionItems(socialConnectionsHubAcceptedSection, socialConnectionsHubPendingSection, list4 != null ? list4.getSocialConnectionsHubPotentialSection() : null, socialConnectionsHubSentSection, 0, 16, null);
    }

    /* renamed from: t3 */
    public final void m264131t3(List<SocialConnectionsHubSuccessResponse.Section> it) {
        ManageSocialCollectionData value;
        ManageSectionItems manageSectionItems = new ManageSectionItems(null, null, null, null, 0, 31, null);
        if (it != null) {
            for (SocialConnectionsHubSuccessResponse.Section section : it) {
                if (section.getSocialConnectionsHubAcceptedSection() != null) {
                    manageSectionItems.m264140g(section.getSocialConnectionsHubAcceptedSection());
                    manageSectionItems.m264139f(manageSectionItems.getSize() + 1);
                } else if (section.getSocialConnectionsHubPendingSection() != null) {
                    manageSectionItems.m264141h(section.getSocialConnectionsHubPendingSection());
                    manageSectionItems.m264139f(manageSectionItems.getSize() + 1);
                } else if (section.getSocialConnectionsHubSentSection() != null) {
                    manageSectionItems.m264143j(section.getSocialConnectionsHubSentSection());
                    manageSectionItems.m264139f(manageSectionItems.getSize() + 1);
                } else if (section.getSocialConnectionsHubPotentialSection() != null) {
                    manageSectionItems.m264142i(section.getSocialConnectionsHubPotentialSection());
                    manageSectionItems.m264139f(manageSectionItems.getSize() + 1);
                }
            }
        }
        InterfaceC5597e0<ManageSocialCollectionData> interfaceC5597e0 = this._socialConnections;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, ManageSocialCollectionData.m264147b(value, null, manageSectionItems, 1, null)));
    }

    /* renamed from: u3 */
    public final void m264132u3(List<SocialConnectionsManageConnectionSuccessResponse.UpdatedSection> data) {
        ManageSocialCollectionData value;
        if (data != null) {
            ManageSectionItems manageSectionItemsM264130s3 = m264130s3();
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                m264133v3(manageSectionItemsM264130s3, (SocialConnectionsManageConnectionSuccessResponse.UpdatedSection) it.next());
            }
            InterfaceC5597e0<ManageSocialCollectionData> interfaceC5597e0 = this._socialConnections;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, ManageSocialCollectionData.m264147b(value, null, manageSectionItemsM264130s3, 1, null)));
        }
    }

    /* renamed from: v3 */
    public final void m264133v3(@NotNull ManageSectionItems manageSocialData, @NotNull SocialConnectionsManageConnectionSuccessResponse.UpdatedSection section) {
        Intrinsics.checkNotNullParameter(manageSocialData, "manageSocialData");
        Intrinsics.checkNotNullParameter(section, "section");
        if (section.getSocialConnectionsHubSentSection() != null) {
            manageSocialData.m264143j(section.getSocialConnectionsHubSentSection());
            return;
        }
        if (section.getSocialConnectionsHubPendingSection() != null) {
            manageSocialData.m264141h(section.getSocialConnectionsHubPendingSection());
        } else if (section.getSocialConnectionsHubPotentialSection() != null) {
            manageSocialData.m264142i(section.getSocialConnectionsHubPotentialSection());
        } else if (section.getSocialConnectionsHubAcceptedSection() != null) {
            manageSocialData.m264140g(section.getSocialConnectionsHubAcceptedSection());
        }
    }
}
