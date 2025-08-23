package vc2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ig2.C34337j7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.uh1;
import nq1.C55864c;
import nq1.ImageCarouselData;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingDialogToolbar;
import qr1.C62959d;
import qr1.C62963h;
import sy.LodgingDialogTriggerMessage;
import sy.PropertyImageGallery;
import sy.PropertyUnit;
import sy.PropertyUnitDetailsDialog;
import sy.RatePlan;

/* compiled from: PropertyGalleryData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\n\u001a\u00020\u0006*\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b*j\u0010\u0013\"2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f22\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f¨\u0006\u0014"}, m122960d2 = {"Lig2/j7;", "", "cardIndex", "Lvc2/c;", "b", "(Lig2/j7;I)Lvc2/c;", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "trigger", "extraAnalyticsData", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvc2/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "imageIndex", "Lvc2/b$a;", "galleryInteractionType", "", "GalleryListImpressionCallback", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vc2.d */
/* loaded from: classes19.dex */
public final class C77628d {
    @NotNull
    /* renamed from: a */
    public static final String m243528a(@NotNull PropertyGalleryData propertyGalleryData, String str, @NotNull String trigger, @NotNull String extraAnalyticsData) {
        Intrinsics.checkNotNullParameter(propertyGalleryData, "<this>");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(extraAnalyticsData, "extraAnalyticsData");
        return str + TypeaheadConstants.DOT_VALUE + trigger + TypeaheadConstants.DOT_VALUE + propertyGalleryData.getRoomTypeCode() + TypeaheadConstants.DOT_VALUE + propertyGalleryData.getRatePlanCode() + TypeaheadConstants.DOT_VALUE + extraAnalyticsData;
    }

    @NotNull
    /* renamed from: b */
    public static final PropertyGalleryData m243529b(@NotNull C34337j7 c34337j7, int i14) {
        ArrayList arrayList;
        ArrayList arrayList2;
        RatePlan ratePlan;
        String id4;
        String id5;
        LodgingDialogTriggerMessage.ClientSideAnalytics clientSideAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        LodgingDialogToolbar.Icon icon;
        Icon icon2;
        PropertyUnit.DetailsDialog detailsDialog;
        PropertyUnitDetailsDialog propertyUnitDetailsDialog;
        PropertyUnitDetailsDialog.Toolbar toolbar;
        LodgingDialogTriggerMessage.ClientSideAnalytics clientSideAnalytics3;
        ClientSideAnalytics clientSideAnalytics4;
        PropertyUnit.DetailsDialog detailsDialog2;
        PropertyUnitDetailsDialog propertyUnitDetailsDialog2;
        PropertyUnitDetailsDialog.Trigger trigger;
        PropertyUnit.DetailsDialog detailsDialog3;
        PropertyUnitDetailsDialog propertyUnitDetailsDialog3;
        PropertyUnitDetailsDialog.Toolbar toolbar2;
        LodgingDialogToolbar lodgingDialogToolbar;
        PropertyUnit.UnitGallery unitGallery;
        PropertyImageGallery propertyImageGallery;
        List<PropertyImageGallery.Gallery> listM221333a;
        PropertyUnit.UnitGallery unitGallery2;
        PropertyImageGallery propertyImageGallery2;
        List<PropertyImageGallery.Gallery> listM221333a2;
        Intrinsics.checkNotNullParameter(c34337j7, "<this>");
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        Integer intOrNull = null;
        if (propertyUnitM102221p == null || (unitGallery2 = propertyUnitM102221p.getUnitGallery()) == null || (propertyImageGallery2 = unitGallery2.getPropertyImageGallery()) == null || (listM221333a2 = propertyImageGallery2.m221333a()) == null) {
            arrayList = null;
        } else {
            List<PropertyImageGallery.Gallery> list = listM221333a2;
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(C55864c.m174313b((PropertyImageGallery.Gallery) it.next()));
            }
            arrayList = arrayList3;
        }
        PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
        if (propertyUnitM102221p2 == null || (unitGallery = propertyUnitM102221p2.getUnitGallery()) == null || (propertyImageGallery = unitGallery.getPropertyImageGallery()) == null || (listM221333a = propertyImageGallery.m221333a()) == null) {
            arrayList2 = null;
        } else {
            List<PropertyImageGallery.Gallery> list2 = listM221333a;
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList4.add(C55864c.m174312a((PropertyImageGallery.Gallery) it4.next()));
            }
            arrayList2 = arrayList4;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return new PropertyGalleryData(null, C41062e.m123518e(new ImageCarouselData("", "", null, null, null, null, null, null, null, null, 1020, null)), null, null, null, null, null, null, null, null, 0, null, 4080, null);
        }
        PropertyUnit propertyUnitM102221p3 = c34337j7.m102221p();
        String title = (propertyUnitM102221p3 == null || (detailsDialog3 = propertyUnitM102221p3.getDetailsDialog()) == null || (propertyUnitDetailsDialog3 = detailsDialog3.getPropertyUnitDetailsDialog()) == null || (toolbar2 = propertyUnitDetailsDialog3.getToolbar()) == null || (lodgingDialogToolbar = toolbar2.getLodgingDialogToolbar()) == null) ? null : lodgingDialogToolbar.getTitle();
        PropertyUnit propertyUnitM102221p4 = c34337j7.m102221p();
        LodgingDialogTriggerMessage lodgingDialogTriggerMessage = (propertyUnitM102221p4 == null || (detailsDialog2 = propertyUnitM102221p4.getDetailsDialog()) == null || (propertyUnitDetailsDialog2 = detailsDialog2.getPropertyUnitDetailsDialog()) == null || (trigger = propertyUnitDetailsDialog2.getTrigger()) == null) ? null : trigger.getLodgingDialogTriggerMessage();
        GalleryTriggerData galleryTriggerData = new GalleryTriggerData(lodgingDialogTriggerMessage != null ? lodgingDialogTriggerMessage.getValue() : null, new C62959d("icon__photo_library", "", uh1.MEDIUM, null, null, null, 56, null), (lodgingDialogTriggerMessage == null || (clientSideAnalytics3 = lodgingDialogTriggerMessage.getClientSideAnalytics()) == null || (clientSideAnalytics4 = clientSideAnalytics3.getClientSideAnalytics()) == null) ? null : new ClientSideAnalytics(clientSideAnalytics4.getLinkName(), clientSideAnalytics4.getReferrerId(), clientSideAnalytics4.getEventType()));
        PropertyUnit propertyUnitM102221p5 = c34337j7.m102221p();
        LodgingDialogToolbar lodgingDialogToolbar2 = (propertyUnitM102221p5 == null || (detailsDialog = propertyUnitM102221p5.getDetailsDialog()) == null || (propertyUnitDetailsDialog = detailsDialog.getPropertyUnitDetailsDialog()) == null || (toolbar = propertyUnitDetailsDialog.getToolbar()) == null) ? null : toolbar.getLodgingDialogToolbar();
        GalleryTriggerData galleryTriggerData2 = new GalleryTriggerData(lodgingDialogToolbar2 != null ? lodgingDialogToolbar2.getTitle() : null, (lodgingDialogToolbar2 == null || (icon = lodgingDialogToolbar2.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : C62963h.m195969j(icon2, null, null, 3, null), (lodgingDialogTriggerMessage == null || (clientSideAnalytics = lodgingDialogTriggerMessage.getClientSideAnalytics()) == null || (clientSideAnalytics2 = clientSideAnalytics.getClientSideAnalytics()) == null) ? null : new ClientSideAnalytics(clientSideAnalytics2.getLinkName(), clientSideAnalytics2.getReferrerId(), clientSideAnalytics2.getEventType()));
        PropertyUnit propertyUnitM102221p6 = c34337j7.m102221p();
        Integer intOrNull2 = (propertyUnitM102221p6 == null || (id5 = propertyUnitM102221p6.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null && (id4 = ratePlan.getId()) != null) {
            intOrNull = StringsKt.toIntOrNull(id4);
        }
        return new PropertyGalleryData(title, arrayList, galleryTriggerData, galleryTriggerData2, null, null, null, arrayList2, intOrNull2, intOrNull, i14, null, 2160, null);
    }

    /* renamed from: c */
    public static /* synthetic */ PropertyGalleryData m243530c(C34337j7 c34337j7, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = -1;
        }
        return m243529b(c34337j7, i14);
    }
}
