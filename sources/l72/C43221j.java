package l72;

import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import j72.AbstractC36213a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.AbstractC43223l;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpCenterDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Ll72/j;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "Ll72/l;", "b", "()Ll72/l;", "Lj72/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lj72/a;", "Ll72/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll72/k;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Ll72/k;", Navigation.CAR_SEARCH_PARAMS, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l72.j */
/* loaded from: classes19.dex */
public final class C43221j {

    /* renamed from: a, reason: from kotlin metadata */
    public final String url;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final HelpCenterUrlParams params = m136399c();

    public C43221j(String str) {
        this.url = str;
    }

    /* renamed from: a */
    public final AbstractC36213a m136397a() {
        HelpCenterUrlParams helpCenterUrlParamsM136399c = m136399c();
        if (helpCenterUrlParamsM136399c.getArticleId() != null) {
            return new AbstractC36213a.ByArticleID(helpCenterUrlParamsM136399c.getArticleId(), helpCenterUrlParamsM136399c.getProduct(), helpCenterUrlParamsM136399c.getProductId());
        }
        if (helpCenterUrlParamsM136399c.getProduct() != null && helpCenterUrlParamsM136399c.getProductId() != null) {
            return new AbstractC36213a.ByArticleProduct(helpCenterUrlParamsM136399c.getProduct(), helpCenterUrlParamsM136399c.getProductId());
        }
        if (Intrinsics.m123810e(helpCenterUrlParamsM136399c.getIsCategory(), InterfaceC20301b.a.f69438p) && helpCenterUrlParamsM136399c.getProduct() != null) {
            return new AbstractC36213a.ByArticleCategory(helpCenterUrlParamsM136399c.getProduct());
        }
        if (helpCenterUrlParamsM136399c.getSearchTerm() != null) {
            return new AbstractC36213a.BySearchTerm(helpCenterUrlParamsM136399c.getSearchTerm());
        }
        return null;
    }

    /* renamed from: b */
    public final AbstractC43223l m136398b() {
        if (this.params.getQuickLinkId() != null) {
            return new AbstractC43223l.QuickLinkId(this.params.getQuickLinkId());
        }
        if (this.params.getIntent() != null) {
            return new AbstractC43223l.IntentMessages(this.params.getIntent());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final l72.HelpCenterUrlParams m136399c() {
        /*
            r11 = this;
            java.lang.String r0 = r11.url
            r1 = 0
            if (r0 == 0) goto Lc
            okhttp3.HttpUrl$Companion r2 = okhttp3.HttpUrl.INSTANCE
            okhttp3.HttpUrl r0 = r2.parse(r0)
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L17
            java.lang.String r2 = "product"
            java.lang.String r2 = r0.queryParameter(r2)
            r6 = r2
            goto L18
        L17:
            r6 = r1
        L18:
            if (r0 == 0) goto L22
            java.lang.String r2 = "productId"
            java.lang.String r2 = r0.queryParameter(r2)
            r5 = r2
            goto L23
        L22:
            r5 = r1
        L23:
            l72.k$a r2 = l72.HelpCenterUrlParams.a.f172800a
            java.util.List r2 = r2.m136407a()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r3 = r2 instanceof java.util.Collection
            if (r3 == 0) goto L39
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L39
            goto L64
        L39:
            java.util.Iterator r2 = r2.iterator()
        L3d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L64
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = r11.url
            if (r4 == 0) goto L3d
            r7 = 0
            r8 = 2
            boolean r3 = kotlin.text.StringsKt.m130301U(r4, r3, r7, r8, r1)
            r4 = 1
            if (r3 != r4) goto L3d
            java.lang.String r11 = r11.url
            if (r11 == 0) goto L62
            java.lang.String r2 = "/"
            java.lang.String r11 = kotlin.text.StringsKt.m130330i1(r11, r2, r1, r8, r1)
        L60:
            r4 = r11
            goto L6d
        L62:
            r4 = r1
            goto L6d
        L64:
            if (r0 == 0) goto L62
            java.lang.String r11 = "articleId"
            java.lang.String r11 = r0.queryParameter(r11)
            goto L60
        L6d:
            if (r0 == 0) goto L77
            java.lang.String r11 = "isCategory"
            java.lang.String r11 = r0.queryParameter(r11)
            r7 = r11
            goto L78
        L77:
            r7 = r1
        L78:
            if (r0 == 0) goto L82
            java.lang.String r11 = "searchTerm"
            java.lang.String r11 = r0.queryParameter(r11)
            r8 = r11
            goto L83
        L82:
            r8 = r1
        L83:
            if (r0 == 0) goto L8d
            java.lang.String r11 = "id"
            java.lang.String r11 = r0.queryParameter(r11)
            r9 = r11
            goto L8e
        L8d:
            r9 = r1
        L8e:
            if (r0 == 0) goto L96
            java.lang.String r11 = "intent"
            java.lang.String r1 = r0.queryParameter(r11)
        L96:
            r10 = r1
            l72.k r3 = new l72.k
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: l72.C43221j.m136399c():l72.k");
    }
}
