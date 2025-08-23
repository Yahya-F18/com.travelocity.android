package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesSubmitVideoScreenFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesSubmitVideoScreenFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/gr;", "Lma/a;", "Lkc/fr;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/fr;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/fr;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.gr */
/* loaded from: classes12.dex */
public final class C39382gr implements InterfaceC46460a<AffiliatesSubmitVideoScreenFragment> {

    /* renamed from: a */
    @NotNull
    public static final C39382gr f152776a = new C39382gr();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("navigationBar", "discardDialog", "submitButton", "contentGuidelines", "impressionAnalytics");

    /* renamed from: c */
    public static final int f152778c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesSubmitVideoScreenFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesSubmitVideoScreenFragment.NavigationBar navigationBar = null;
        AffiliatesSubmitVideoScreenFragment.DiscardDialog discardDialog = null;
        AffiliatesSubmitVideoScreenFragment.SubmitButton submitButton = null;
        AffiliatesSubmitVideoScreenFragment.ContentGuidelines contentGuidelines = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                navigationBar = (AffiliatesSubmitVideoScreenFragment.NavigationBar) C46463b.m146339c(C39528kr.f153422a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                discardDialog = (AffiliatesSubmitVideoScreenFragment.DiscardDialog) C46463b.m146339c(C39455ir.f153113a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                submitButton = (AffiliatesSubmitVideoScreenFragment.SubmitButton) C46463b.m146339c(C39565lr.f153570a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                contentGuidelines = (AffiliatesSubmitVideoScreenFragment.ContentGuidelines) C46463b.m146339c(C39419hr.f152932a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C39491jr.f153296a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (navigationBar == null) {
            C46471f.m146418a(reader, "navigationBar");
            throw new KotlinNothingValueException();
        }
        if (discardDialog == null) {
            C46471f.m146418a(reader, "discardDialog");
            throw new KotlinNothingValueException();
        }
        if (submitButton == null) {
            C46471f.m146418a(reader, "submitButton");
            throw new KotlinNothingValueException();
        }
        if (contentGuidelines == null) {
            C46471f.m146418a(reader, "contentGuidelines");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new AffiliatesSubmitVideoScreenFragment(navigationBar, discardDialog, submitButton, contentGuidelines, listFromJson);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesSubmitVideoScreenFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("navigationBar");
        C46463b.m146339c(C39528kr.f153422a, true).toJson(writer, customScalarAdapters, value.getNavigationBar());
        writer.mo193593r0("discardDialog");
        C46463b.m146339c(C39455ir.f153113a, true).toJson(writer, customScalarAdapters, value.getDiscardDialog());
        writer.mo193593r0("submitButton");
        C46463b.m146339c(C39565lr.f153570a, true).toJson(writer, customScalarAdapters, value.getSubmitButton());
        writer.mo193593r0("contentGuidelines");
        C46463b.m146339c(C39419hr.f152932a, true).toJson(writer, customScalarAdapters, value.getContentGuidelines());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39491jr.f153296a, true)).toJson(writer, customScalarAdapters, value.m117597c());
    }
}
