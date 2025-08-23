package hx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ey1.InterfaceC26106b;
import java.util.List;
import java.util.NoSuchElementException;
import jx1.DealsSearchFormData;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import p577rj.DealsSearchFormQuery;
import q10.EgdsSearchFormTravelersField;
import tj.DealsShoppingButton;
import tj.DealsShoppingProductContentSectionGroupContainer;
import tj.DealsShoppingProductContentSectionGroupContent;
import tj.DealsShoppingProductForm;
import tj.DealsShoppingProductFormAction;
import tj.DealsShoppingProductFormInputElement;
import uz2.AbstractC76863d;

/* compiled from: DealsSearchFormResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\r\u001a\u0004\u0018\u00010\u0003*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u0003*\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lhx1/a;", "Ley1/b;", "Lrj/a$c;", "Ljx1/b;", "<init>", "()V", "remote", PhoneLaunchActivity.TAG, "(Lrj/a$c;)Ljx1/b;", "e", "Lrj/a$b;", "Ljx1/b$a;", "dealLinkTexts", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrj/a$b;Ljx1/b$a;)Ljx1/b;", "Ltj/n;", "d", "(Ltj/n;Ljx1/b$a;)Ljx1/b;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hx1.a */
/* loaded from: classes18.dex */
public final class C33267a implements InterfaceC26106b<DealsSearchFormQuery.Data, DealsSearchFormData> {
    @Override // ey1.InterfaceC26106b
    @NotNull
    /* renamed from: b */
    public AbstractC76863d<DealsSearchFormData> mo77404b(@NotNull AbstractC76863d<? extends DealsSearchFormQuery.Data> abstractC76863d) {
        return InterfaceC26106b.a.m77405a(this, abstractC76863d);
    }

    /* renamed from: c */
    public final DealsSearchFormData m98556c(DealsSearchFormQuery.ContentContainer contentContainer, DealsSearchFormData.DealsSearchFormLink dealsSearchFormLink) {
        DealsShoppingProductContentSectionGroupContainer.Content content;
        DealsShoppingProductContentSectionGroupContent dealsShoppingProductContentSectionGroupContent;
        List<DealsShoppingProductContentSectionGroupContainer.Content> listM228830a = contentContainer.getDealsShoppingProductContentSectionGroupContainer().m228830a();
        if (listM228830a == null || (content = (DealsShoppingProductContentSectionGroupContainer.Content) CollectionsKt.firstOrNull(listM228830a)) == null || (dealsShoppingProductContentSectionGroupContent = content.getDealsShoppingProductContentSectionGroupContent()) == null) {
            return null;
        }
        return m98557d(dealsShoppingProductContentSectionGroupContent, dealsSearchFormLink);
    }

    /* renamed from: d */
    public final DealsSearchFormData m98557d(DealsShoppingProductContentSectionGroupContent dealsShoppingProductContentSectionGroupContent, DealsSearchFormData.DealsSearchFormLink dealsSearchFormLink) {
        DealsShoppingProductForm dealsShoppingProductForm;
        DealsShoppingProductForm.Analytics analytics;
        DealsShoppingProductFormAction dealsShoppingProductFormAction;
        DealsShoppingProductFormAction.OnShoppingButton onShoppingButton;
        DealsShoppingButton dealsShoppingButton;
        DealsShoppingProductFormInputElement dealsShoppingProductFormInputElement;
        DealsShoppingProductFormInputElement dealsShoppingProductFormInputElement2;
        DealsShoppingProductForm dealsShoppingProductForm2;
        DealsShoppingProductForm dealsShoppingProductForm3;
        DealsShoppingProductContentSectionGroupContent.OnShoppingProductForm onShoppingProductForm = dealsShoppingProductContentSectionGroupContent.getOnShoppingProductForm();
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = null;
        List<DealsShoppingProductForm.FormInput> listM228848c = (onShoppingProductForm == null || (dealsShoppingProductForm3 = onShoppingProductForm.getDealsShoppingProductForm()) == null) ? null : dealsShoppingProductForm3.m228848c();
        DealsShoppingProductContentSectionGroupContent.OnShoppingProductForm onShoppingProductForm2 = dealsShoppingProductContentSectionGroupContent.getOnShoppingProductForm();
        DealsShoppingProductForm.Action action = (onShoppingProductForm2 == null || (dealsShoppingProductForm2 = onShoppingProductForm2.getDealsShoppingProductForm()) == null) ? null : dealsShoppingProductForm2.getAction();
        if (listM228848c != null) {
            for (DealsShoppingProductForm.FormInput formInput : listM228848c) {
                if (Intrinsics.m123810e(formInput.get__typename(), "EGDSSearchFormLocationField")) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        formInput = null;
        if (listM228848c != null) {
            for (DealsShoppingProductForm.FormInput formInput2 : listM228848c) {
                if (Intrinsics.m123810e(formInput2.get__typename(), "EGDSSearchFormTravelersField")) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        formInput2 = null;
        EgdsSearchFormLocationField egdsSearchFormLocationField = (formInput == null || (dealsShoppingProductFormInputElement2 = formInput.getDealsShoppingProductFormInputElement()) == null) ? null : dealsShoppingProductFormInputElement2.getEgdsSearchFormLocationField();
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = (formInput2 == null || (dealsShoppingProductFormInputElement = formInput2.getDealsShoppingProductFormInputElement()) == null) ? null : dealsShoppingProductFormInputElement.getEgdsSearchFormTravelersField();
        String primary = (action == null || (dealsShoppingProductFormAction = action.getDealsShoppingProductFormAction()) == null || (onShoppingButton = dealsShoppingProductFormAction.getOnShoppingButton()) == null || (dealsShoppingButton = onShoppingButton.getDealsShoppingButton()) == null) ? null : dealsShoppingButton.getPrimary();
        DealsShoppingProductContentSectionGroupContent.OnShoppingProductForm onShoppingProductForm3 = dealsShoppingProductContentSectionGroupContent.getOnShoppingProductForm();
        if (onShoppingProductForm3 != null && (dealsShoppingProductForm = onShoppingProductForm3.getDealsShoppingProductForm()) != null && (analytics = dealsShoppingProductForm.getAnalytics()) != null) {
            uisPrimeClientSideAnalytics = analytics.getUisPrimeClientSideAnalytics();
        }
        return new DealsSearchFormData(egdsSearchFormLocationField, egdsSearchFormTravelersField, primary, dealsSearchFormLink, uisPrimeClientSideAnalytics);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final jx1.DealsSearchFormData m98558e(p577rj.DealsSearchFormQuery.Data r7) {
        /*
            r6 = this;
            rj.a$d r0 = r7.getDealsGroup()
            r1 = 0
            if (r0 == 0) goto L22
            rj.a$e r0 = r0.getDealsSearchInfo()
            if (r0 == 0) goto L22
            rj.a$f r0 = r0.getErrorResponse()
            if (r0 == 0) goto L22
            ih.e r0 = r0.getDealErrorResponse()
            if (r0 == 0) goto L22
            md0.yc0 r0 = r0.getErrorType()
            md0.yc0 r2 = md0.yc0.f206670h
            if (r0 != r2) goto L22
            return r1
        L22:
            rj.a$d r7 = r7.getDealsGroup()
            if (r7 == 0) goto L33
            rj.a$e r7 = r7.getDealsSearchInfo()
            if (r7 == 0) goto L33
            rj.a$h r7 = r7.getSearchData()
            goto L34
        L33:
            r7 = r1
        L34:
            if (r7 == 0) goto L61
            java.util.List r0 = r7.m204857b()
            if (r0 == 0) goto L61
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.C41064g.m123540y(r0, r3)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L4d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L62
            java.lang.Object r3 = r0.next()
            rj.a$g r3 = (p577rj.DealsSearchFormQuery.Link) r3
            tj.d r3 = r3.getDealsLink()
            r2.add(r3)
            goto L4d
        L61:
            r2 = r1
        L62:
            if (r2 != 0) goto L68
            java.util.List r2 = kotlin.collections.C41063f.m123527n()
        L68:
            if (r7 == 0) goto Lc8
            java.util.List r0 = r7.m204857b()
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            rj.a$g r0 = (p577rj.DealsSearchFormQuery.Link) r0
            if (r0 == 0) goto Lc8
            tj.d r0 = r0.getDealsLink()
            if (r0 == 0) goto Lc8
            java.lang.String r0 = r0.getActionId()
            if (r0 == 0) goto Lc8
            rj.a$i r3 = r7.getShoppingJoinListContainer()
            ck.p r3 = r3.getDealsShoppingProductJoinListContainer()
            java.util.List r3 = r3.m34105a()
            if (r3 == 0) goto Lc8
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L98:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lbe
            java.lang.Object r4 = r3.next()
            r5 = r4
            ck.p$a r5 = (ck.DealsShoppingProductJoinListContainer.Action) r5
            ck.p$b r5 = r5.getOnShoppingNavigateToOverlay()
            if (r5 == 0) goto Lb6
            ck.a r5 = r5.getDealsShoppingNavigateToOverlay()
            if (r5 == 0) goto Lb6
            java.lang.String r5 = r5.getActionId()
            goto Lb7
        Lb6:
            r5 = r1
        Lb7:
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r5, r0)
            if (r5 == 0) goto L98
            goto Lbf
        Lbe:
            r4 = r1
        Lbf:
            ck.p$a r4 = (ck.DealsShoppingProductJoinListContainer.Action) r4
            if (r4 == 0) goto Lc8
            ck.p$b r0 = r4.getOnShoppingNavigateToOverlay()
            goto Lc9
        Lc8:
            r0 = r1
        Lc9:
            if (r7 == 0) goto Le3
            java.util.List r7 = r7.m204856a()
            if (r7 == 0) goto Le3
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r7)
            rj.a$b r7 = (p577rj.DealsSearchFormQuery.ContentContainer) r7
            if (r7 == 0) goto Le3
            jx1.b$a r1 = new jx1.b$a
            r1.<init>(r2, r0)
            jx1.b r6 = r6.m98556c(r7, r1)
            return r6
        Le3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: hx1.C33267a.m98558e(rj.a$c):jx1.b");
    }

    @Override // ey1.InterfaceC26106b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public DealsSearchFormData mo77403a(DealsSearchFormQuery.Data remote) {
        if (remote != null) {
            return m98558e(remote);
        }
        return null;
    }
}
