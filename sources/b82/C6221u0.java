package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.identity.common.C9302q0;
import ge.EgdsSpannableText;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p251fw.EGDSSpannableText;
import p251fw.IdentitySpannableTextField;

/* compiled from: SpannableTextProviderImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lb82/u0;", "Lb82/t0;", "Lfw/e6;", "identitySpannableTextField", "", "Lfw/e6$b;", "linkAnalytics", "<init>", "(Lfw/e6;Ljava/util/List;)V", "Lge/n7$b;", "b", "()Ljava/util/List;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "url", "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lfw/v7;", "Lfw/e6;", "Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b82.u0 */
/* loaded from: classes19.dex */
public final class C6221u0 implements InterfaceC6219t0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final IdentitySpannableTextField identitySpannableTextField;

    /* renamed from: b, reason: from kotlin metadata */
    public final List<IdentitySpannableTextField.LinkAnalytic> linkAnalytics;

    public C6221u0(@NotNull IdentitySpannableTextField identitySpannableTextField, List<IdentitySpannableTextField.LinkAnalytic> list) {
        Intrinsics.checkNotNullParameter(identitySpannableTextField, "identitySpannableTextField");
        this.identitySpannableTextField = identitySpannableTextField;
        this.linkAnalytics = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    @Override // b82.InterfaceC6219t0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p251fw.LoginAnalyticsInteractionEvent mo27435a(@org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            fw.e6 r0 = r4.identitySpannableTextField
            fw.e6$c r0 = r0.getText()
            r1 = 0
            if (r0 == 0) goto L7e
            fw.h0 r0 = r0.getEGDSSpannableText()
            if (r0 == 0) goto L7e
            java.util.List r0 = r0.m83897b()
            if (r0 == 0) goto L7e
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L20:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L62
            java.lang.Object r2 = r0.next()
            r3 = r2
            fw.h0$a r3 = (p251fw.EGDSSpannableText.InlineContent) r3
            fw.k0 r3 = r3.getEGDSSpannableTextItem()
            fw.m0 r3 = r3.getEGDSText()
            if (r3 == 0) goto L5a
            fw.o0 r3 = r3.getEgdsIdentityStandardLink()
            if (r3 == 0) goto L5a
            fw.o0$a r3 = r3.getLinkAction()
            if (r3 == 0) goto L5a
            ke.s3 r3 = r3.getUiLinkAction()
            if (r3 == 0) goto L5a
            ke.s3$b r3 = r3.getResource()
            if (r3 == 0) goto L5a
            ke.p4 r3 = r3.getUri()
            if (r3 == 0) goto L5a
            java.lang.String r3 = r3.getValue()
            goto L5b
        L5a:
            r3 = r1
        L5b:
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r5)
            if (r3 == 0) goto L20
            goto L63
        L62:
            r2 = r1
        L63:
            fw.h0$a r2 = (p251fw.EGDSSpannableText.InlineContent) r2
            if (r2 == 0) goto L7e
            fw.k0 r5 = r2.getEGDSSpannableTextItem()
            if (r5 == 0) goto L7e
            fw.m0 r5 = r5.getEGDSText()
            if (r5 == 0) goto L7e
            fw.o0 r5 = r5.getEgdsIdentityStandardLink()
            if (r5 == 0) goto L7e
            java.lang.String r5 = r5.getEgdsElementId()
            goto L7f
        L7e:
            r5 = r1
        L7f:
            java.util.List<fw.e6$b> r4 = r4.linkAnalytics
            if (r4 == 0) goto Lc3
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L89:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La5
            java.lang.Object r0 = r4.next()
            r2 = r0
            fw.e6$b r2 = (p251fw.IdentitySpannableTextField.LinkAnalytic) r2
            fw.w0 r2 = r2.getIdentityAnalyticsPair()
            java.lang.String r2 = r2.getElementId()
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r5)
            if (r2 == 0) goto L89
            goto La6
        La5:
            r0 = r1
        La6:
            fw.e6$b r0 = (p251fw.IdentitySpannableTextField.LinkAnalytic) r0
            if (r0 == 0) goto Lc3
            fw.w0 r4 = r0.getIdentityAnalyticsPair()
            if (r4 == 0) goto Lc3
            java.util.List r4 = r4.m84442a()
            if (r4 == 0) goto Lc3
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            fw.w0$a r4 = (p251fw.IdentityAnalyticsPair.Analytic) r4
            if (r4 == 0) goto Lc3
            fw.v7 r4 = r4.getLoginAnalyticsInteractionEvent()
            return r4
        Lc3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b82.C6221u0.mo27435a(java.lang.String):fw.v7");
    }

    @Override // b82.InterfaceC6219t0
    @NotNull
    /* renamed from: b */
    public List<EgdsSpannableText.InlineContent> mo27436b() {
        EGDSSpannableText eGDSSpannableText;
        List<EGDSSpannableText.InlineContent> listM83897b;
        IdentitySpannableTextField.Text text = this.identitySpannableTextField.getText();
        List<EgdsSpannableText.InlineContent> listM36554g = (text == null || (eGDSSpannableText = text.getEGDSSpannableText()) == null || (listM83897b = eGDSSpannableText.m83897b()) == null) ? null : C9302q0.m36554g(listM83897b);
        return listM36554g == null ? C41063f.m123527n() : listM36554g;
    }

    @Override // b82.InterfaceC6219t0
    @NotNull
    /* renamed from: c */
    public String mo27437c() {
        EGDSSpannableText eGDSSpannableText;
        IdentitySpannableTextField.Text text = this.identitySpannableTextField.getText();
        String text2 = (text == null || (eGDSSpannableText = text.getEGDSSpannableText()) == null) ? null : eGDSSpannableText.getText();
        return text2 == null ? "" : text2;
    }
}
