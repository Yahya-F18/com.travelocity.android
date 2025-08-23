package ki2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.el0;
import md0.o82;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p293hj.ManagedBannerContentQuery;
import p351jj.BannerAdditionalInfoFragment;
import p351jj.BannerCallToActionsFragment;
import p351jj.BannerDescriptionFragment;
import p351jj.BannerEGDSUnorderedListFragment;
import p351jj.EgdsListItemTextFragment;
import p351jj.RichTextFragment;
import re.EgdsPlainTextFragment;
import sb3.EnumC68177b;

/* compiled from: extensions.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a7\u0010\b\u001a\u00020\u0006*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\n\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\r*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u00020\r*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0015\u001a\u00020\r*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\r*\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001b\u001a\u00020\r*\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u00020\r*\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010!\u001a\u00020\r*\u00020 ¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010$\u001a\u00020\u0002*\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%\u001a/\u0010,\u001a\u0004\u0018\u00010+*\u0004\u0018\u00010&2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010/\u001a\u0004\u0018\u00010#*\u00020.¢\u0006\u0004\b/\u00100\u001a\u0013\u00102\u001a\u000201*\u0004\u0018\u00010#¢\u0006\u0004\b2\u00103\u001a\u0011\u00104\u001a\u00020\r*\u00020.¢\u0006\u0004\b4\u00105\u001a\u0011\u00106\u001a\u00020\r*\u00020.¢\u0006\u0004\b6\u00105\u001a\u0011\u00107\u001a\u00020\r*\u00020.¢\u0006\u0004\b7\u00105\u001a\u0011\u00108\u001a\u00020\r*\u00020.¢\u0006\u0004\b8\u00105¨\u00069"}, m122960d2 = {"", "Ljj/m$a;", "Lmd3/c;", "theme", "Lkotlin/Function1;", "Lke/s3;", "", "onContentLinkClicked", "s", "(Ljava/util/List;Lmd3/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "x", "(Ljj/m$a;Lmd3/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lhj/a$a;", "", "l", "(Lhj/a$a;)Z", "Ljj/a$a;", "n", "(Ljj/a$a;)Z", "m", "(Ljava/util/List;)Z", "o", "(Ljj/m$a;)Z", "Ljj/p;", "q", "(Ljj/p;)Z", "Ljj/p$a;", "p", "(Ljj/p$a;)Z", "Lge/n7;", "k", "(Lge/n7;)Z", "Lge/n7$b;", "j", "(Lge/n7$b;)Z", "Lmd0/el0;", "w", "(Lmd0/el0;)Lmd3/c;", "Lmd0/um0;", "Li2/j;", "align", "Lmd3/d;", "fontWeight", "Lmd3/a;", "u", "(Lmd0/um0;Lmd3/c;ILmd3/d;)Lmd3/a;", "Lhj/a$h;", "r", "(Lhj/a$h;)Lmd0/el0;", "Lsb3/b;", "e", "(Lmd0/el0;)Lsb3/b;", "h", "(Lhj/a$h;)Z", "i", "g", PhoneLaunchActivity.TAG, "managed-banners_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ki2.x */
/* loaded from: classes18.dex */
public final class C40533x {

    /* compiled from: extensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ki2.x$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f157792a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f157793b;

        static {
            int[] iArr = new int[el0.values().length];
            try {
                iArr[el0.f190484g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[el0.f190485h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[el0.f190486i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[el0.f190487j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[el0.f190488k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f157792a = iArr;
            int[] iArr2 = new int[um0.values().length];
            try {
                iArr2[um0.f202300g.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[um0.f202301h.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[um0.f202302i.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[um0.f202303j.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[um0.f202304k.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[um0.f202305l.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[um0.f202306m.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[um0.f202307n.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            f157793b = iArr2;
        }
    }

    /* renamed from: A */
    public static final Unit m121716A(BannerDescriptionFragment.Content content, EnumC52075c enumC52075c, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121740x(content, enumC52075c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: e */
    public static final EnumC68177b m121721e(el0 el0Var) {
        int i14 = el0Var == null ? -1 : a.f157792a[el0Var.ordinal()];
        if (i14 == -1) {
            return EnumC68177b.f272717i;
        }
        if (i14 == 1) {
            return EnumC68177b.f272721m;
        }
        try {
            return EnumC68177b.valueOf(el0Var.name());
        } catch (Exception unused) {
            return EnumC68177b.f272717i;
        }
    }

    /* renamed from: f */
    public static final boolean m121722f(@NotNull ManagedBannerContentQuery.ManagedBannerContent managedBannerContent) {
        BannerCallToActionsFragment bannerCallToActionsFragment;
        Intrinsics.checkNotNullParameter(managedBannerContent, "<this>");
        ManagedBannerContentQuery.CallToActions callToActions = managedBannerContent.getCallToActions();
        List<BannerCallToActionsFragment.Item> listM109627a = (callToActions == null || (bannerCallToActionsFragment = callToActions.getBannerCallToActionsFragment()) == null) ? null : bannerCallToActionsFragment.m109627a();
        return !(listM109627a == null || listM109627a.isEmpty());
    }

    /* renamed from: g */
    public static final boolean m121723g(@NotNull ManagedBannerContentQuery.ManagedBannerContent managedBannerContent) {
        Intrinsics.checkNotNullParameter(managedBannerContent, "<this>");
        return !m121728l(managedBannerContent.getAdditionalInfo());
    }

    /* renamed from: h */
    public static final boolean m121724h(@NotNull ManagedBannerContentQuery.ManagedBannerContent managedBannerContent) {
        ManagedBannerContentQuery.OnIcon onIcon;
        Icon icon;
        ManagedBannerContentQuery.OnMark onMark;
        Intrinsics.checkNotNullParameter(managedBannerContent, "<this>");
        ManagedBannerContentQuery.Graphic graphic = managedBannerContent.getGraphic();
        String id4 = null;
        String id5 = (graphic == null || (onMark = graphic.getOnMark()) == null) ? null : onMark.getId();
        if (id5 != null && id5.length() != 0) {
            return true;
        }
        ManagedBannerContentQuery.Graphic graphic2 = managedBannerContent.getGraphic();
        if (graphic2 != null && (onIcon = graphic2.getOnIcon()) != null && (icon = onIcon.getIcon()) != null) {
            id4 = icon.getId();
        }
        return (id4 == null || id4.length() == 0) ? false : true;
    }

    /* renamed from: i */
    public static final boolean m121725i(@NotNull ManagedBannerContentQuery.ManagedBannerContent managedBannerContent) {
        BannerDescriptionFragment bannerDescriptionFragment;
        EgdsHeading egdsHeading;
        EgdsHeading egdsHeading2;
        Intrinsics.checkNotNullParameter(managedBannerContent, "<this>");
        ManagedBannerContentQuery.Header header = managedBannerContent.getHeader();
        List<BannerDescriptionFragment.Content> listM109649a = null;
        String text = (header == null || (egdsHeading2 = header.getEgdsHeading()) == null) ? null : egdsHeading2.getText();
        if (text != null && text.length() != 0) {
            return true;
        }
        ManagedBannerContentQuery.SubHeader subHeader = managedBannerContent.getSubHeader();
        String text2 = (subHeader == null || (egdsHeading = subHeader.getEgdsHeading()) == null) ? null : egdsHeading.getText();
        if (text2 != null && text2.length() != 0) {
            return true;
        }
        ManagedBannerContentQuery.Description description = managedBannerContent.getDescription();
        if (description != null && (bannerDescriptionFragment = description.getBannerDescriptionFragment()) != null) {
            listM109649a = bannerDescriptionFragment.m109649a();
        }
        return !m121729m(listM109649a);
    }

    /* renamed from: j */
    public static final boolean m121726j(@NotNull EgdsSpannableText.InlineContent inlineContent) {
        Intrinsics.checkNotNullParameter(inlineContent, "<this>");
        EgdsHeading egdsHeading = inlineContent.getEgdsHeading();
        String text = egdsHeading != null ? egdsHeading.getText() : null;
        if (text != null && text.length() != 0) {
            return false;
        }
        EgdsInlineLink egdsInlineLink = inlineContent.getEgdsInlineLink();
        String text2 = egdsInlineLink != null ? egdsInlineLink.getText() : null;
        if (text2 != null && text2.length() != 0) {
            return false;
        }
        EgdsPlainText egdsPlainText = inlineContent.getEgdsPlainText();
        String text3 = egdsPlainText != null ? egdsPlainText.getText() : null;
        if (text3 != null && text3.length() != 0) {
            return false;
        }
        EgdsGraphicText egdsGraphicText = inlineContent.getEgdsGraphicText();
        String text4 = egdsGraphicText != null ? egdsGraphicText.getText() : null;
        if (text4 != null && text4.length() != 0) {
            return false;
        }
        EgdsStandardLink egdsStandardLink = inlineContent.getEgdsStandardLink();
        String text5 = egdsStandardLink != null ? egdsStandardLink.getText() : null;
        if (text5 != null && text5.length() != 0) {
            return false;
        }
        EgdsStylizedText egdsStylizedText = inlineContent.getEgdsStylizedText();
        String text6 = egdsStylizedText != null ? egdsStylizedText.getText() : null;
        return text6 == null || text6.length() == 0;
    }

    /* renamed from: k */
    public static final boolean m121727k(EgdsSpannableText egdsSpannableText) {
        if (egdsSpannableText != null) {
            if (egdsSpannableText.getText().length() > 0) {
                return false;
            }
            List<EgdsSpannableText.InlineContent> listM87961d = egdsSpannableText.m87961d();
            if ((listM87961d instanceof Collection) && listM87961d.isEmpty()) {
                return true;
            }
            Iterator<T> it = listM87961d.iterator();
            while (it.hasNext()) {
                if (!m121726j((EgdsSpannableText.InlineContent) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: l */
    public static final boolean m121728l(ManagedBannerContentQuery.AdditionalInfo additionalInfo) {
        BannerAdditionalInfoFragment bannerAdditionalInfoFragment;
        List<BannerAdditionalInfoFragment.Content> listM109615a;
        if (additionalInfo != null && (bannerAdditionalInfoFragment = additionalInfo.getBannerAdditionalInfoFragment()) != null && (listM109615a = bannerAdditionalInfoFragment.m109615a()) != null) {
            List<BannerAdditionalInfoFragment.Content> list = listM109615a;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!m121730n((BannerAdditionalInfoFragment.Content) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: m */
    public static final boolean m121729m(List<BannerDescriptionFragment.Content> list) {
        if (list != null) {
            List<BannerDescriptionFragment.Content> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return true;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!m121731o((BannerDescriptionFragment.Content) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: n */
    public static final boolean m121730n(@NotNull BannerAdditionalInfoFragment.Content content) {
        Intrinsics.checkNotNullParameter(content, "<this>");
        EgdsStandardLink egdsStandardLink = content.getEgdsStandardLink();
        String text = egdsStandardLink != null ? egdsStandardLink.getText() : null;
        if ((text != null && text.length() != 0) || !m121727k(content.getEgdsSpannableText())) {
            return false;
        }
        RichTextFragment richTextFragment = content.getRichTextFragment();
        String value = richTextFragment != null ? richTextFragment.getValue() : null;
        return value == null || value.length() == 0;
    }

    /* renamed from: o */
    public static final boolean m121731o(BannerDescriptionFragment.Content content) {
        EgdsHeading egdsHeading;
        RichTextFragment richTextFragment;
        String value = (content == null || (richTextFragment = content.getRichTextFragment()) == null) ? null : richTextFragment.getValue();
        if (value != null && value.length() != 0) {
            return false;
        }
        String text = (content == null || (egdsHeading = content.getEgdsHeading()) == null) ? null : egdsHeading.getText();
        if (text != null && text.length() != 0) {
            return false;
        }
        if (m121727k(content != null ? content.getEgdsSpannableText() : null)) {
            return m121733q(content != null ? content.getBannerEGDSUnorderedListFragment() : null);
        }
        return false;
    }

    /* renamed from: p */
    public static final boolean m121732p(@NotNull BannerEGDSUnorderedListFragment.Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        EgdsListItemTextFragment egdsListItemTextFragment = item.getEgdsListItemTextFragment();
        EgdsHeading egdsHeading = egdsListItemTextFragment.getEgdsHeading();
        String text = egdsHeading != null ? egdsHeading.getText() : null;
        if (text != null && text.length() != 0) {
            return false;
        }
        EgdsSpannableText egdsSpannableText = egdsListItemTextFragment.getEgdsSpannableText();
        String text2 = egdsSpannableText != null ? egdsSpannableText.getText() : null;
        if (text2 != null && text2.length() != 0) {
            return false;
        }
        EgdsParagraph egdsParagraph = egdsListItemTextFragment.getEgdsParagraph();
        String text3 = egdsParagraph != null ? egdsParagraph.getText() : null;
        if (text3 != null && text3.length() != 0) {
            return false;
        }
        EgdsPlainTextFragment egdsPlainTextFragment = egdsListItemTextFragment.getEgdsPlainTextFragment();
        String text4 = egdsPlainTextFragment != null ? egdsPlainTextFragment.getText() : null;
        return text4 == null || text4.length() == 0;
    }

    /* renamed from: q */
    public static final boolean m121733q(BannerEGDSUnorderedListFragment bannerEGDSUnorderedListFragment) {
        if (bannerEGDSUnorderedListFragment != null) {
            List<BannerEGDSUnorderedListFragment.Item> listM109659a = bannerEGDSUnorderedListFragment.m109659a();
            if ((listM109659a instanceof Collection) && listM109659a.isEmpty()) {
                return true;
            }
            Iterator<T> it = listM109659a.iterator();
            while (it.hasNext()) {
                if (!m121732p((BannerEGDSUnorderedListFragment.Item) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: r */
    public static final el0 m121734r(@NotNull ManagedBannerContentQuery.ManagedBannerContent managedBannerContent) {
        String strName;
        Intrinsics.checkNotNullParameter(managedBannerContent, "<this>");
        o82 managedBannerTheme = managedBannerContent.getManagedBannerTheme();
        if (managedBannerTheme == null || (strName = managedBannerTheme.name()) == null) {
            return null;
        }
        return el0.INSTANCE.m149471b(strName);
    }

    /* renamed from: s */
    public static final void m121735s(final List<BannerDescriptionFragment.Content> list, @NotNull EnumC52075c theme, @NotNull Function1<? super UiLinkAction, Unit> onContentLinkClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final EnumC52075c enumC52075c;
        final Function1<? super UiLinkAction, Unit> function1;
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(onContentLinkClicked, "onContentLinkClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-414163231);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(theme) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onContentLinkClicked) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            enumC52075c = theme;
            function1 = onContentLinkClicked;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-414163231, i15, -1, "com.eg.shareduicomponents.managedbanners.internal.toBannerContent (extensions.kt:33)");
            }
            C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), "BannerContentSpacer"), interfaceC3048aMo12172C, 0);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    m121740x((BannerDescriptionFragment.Content) it.next(), theme, onContentLinkClicked, interfaceC3048aMo12172C, i15 & 1008, 0);
                }
            }
            enumC52075c = theme;
            function1 = onContentLinkClicked;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ki2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40533x.m121736t(list, enumC52075c, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m121736t(List list, EnumC52075c enumC52075c, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121735s(list, enumC52075c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final AbstractC52073a m121737u(um0 um0Var, @NotNull EnumC52075c theme, int i14, @NotNull EnumC52076d fontWeight) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        switch (um0Var == null ? -1 : a.f157793b[um0Var.ordinal()]) {
            case 1:
                return new AbstractC52073a.i(fontWeight, theme, i14, null, 8, null);
            case 2:
                return new AbstractC52073a.h(fontWeight, theme, i14, null, 8, null);
            case 3:
                return new AbstractC52073a.g(fontWeight, theme, i14, null, 8, null);
            case 4:
                return new AbstractC52073a.f(fontWeight, theme, i14, null, 8, null);
            case 5:
                return new AbstractC52073a.e(fontWeight, theme, i14, null, 8, null);
            case 6:
                return new AbstractC52073a.d(fontWeight, theme, i14, null, 8, null);
            case 7:
                return new AbstractC52073a.c(fontWeight, theme, i14, null, 8, null);
            case 8:
                return new AbstractC52073a.b(fontWeight, theme, i14, null, 8, null);
            default:
                return null;
        }
    }

    /* renamed from: v */
    public static /* synthetic */ AbstractC52073a m121738v(um0 um0Var, EnumC52075c enumC52075c, int i14, EnumC52076d enumC52076d, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            enumC52076d = EnumC52076d.f208148e;
        }
        return m121737u(um0Var, enumC52075c, i14, enumC52076d);
    }

    @NotNull
    /* renamed from: w */
    public static final EnumC52075c m121739w(el0 el0Var) {
        int i14 = el0Var == null ? -1 : a.f157792a[el0Var.ordinal()];
        return (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4 || i14 == 5) ? EnumC52075c.f208141l : EnumC52075c.f208134e;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121740x(@org.jetbrains.annotations.NotNull final p351jj.BannerDescriptionFragment.Content r16, @org.jetbrains.annotations.NotNull md3.EnumC52075c r17, kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ki2.C40533x.m121740x(jj.m$a, md3.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m121741y(UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m121742z(Function1 function1, AbstractC9070a textAction) {
        Intrinsics.checkNotNullParameter(textAction, "textAction");
        if (textAction instanceof AbstractC9070a.a) {
            function1.invoke(((AbstractC9070a.a) textAction).getLink());
        }
        return Unit.f159932a;
    }
}
