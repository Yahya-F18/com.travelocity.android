package z12;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import ke.Mark;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.lv0;
import md0.um0;
import md0.wt0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p485oo.ExperimentalAction;
import p485oo.ExperimentalInfoSection;
import p485oo.ExperimentalInfoSectionDescriptions;
import p485oo.ExperimentalInfoSectionSubTitle;
import p485oo.ExperimentalInfoSectionTitle;
import p485oo.ExperimentalLink;
import p485oo.ExperimentalLinkAction;
import qq1.C62919e0;
import re.EgdsStylizedTextFragment;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import y12.ClientSideAnalytics;
import y12.Descriptions;
import y12.EGDSStandardBadge;
import y12.ExperimentalAction;
import y12.ExperimentalLink;
import y12.ExperimentalModal;
import y12.Graphic;
import y12.Illustration;
import y12.InfoSectionConfig;
import y12.SubTitle;
import y12.Title;

/* compiled from: InfoSiteMapper.kt */
@Metadata(m122959d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0016\u001a\u00020\u0015*\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0015\u0010\u001d\u001a\u0004\u0018\u00010\r*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010!\u001a\u00020 *\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010%\u001a\u00020$*\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010)\u001a\u00020(*\u00020'H\u0000¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010,\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0013\u00100\u001a\u00020/*\u00020.H\u0002¢\u0006\u0004\b0\u00101\u001a\u0013\u00104\u001a\u000203*\u000202H\u0002¢\u0006\u0004\b4\u00105\u001a\u0013\u00108\u001a\u000207*\u000206H\u0002¢\u0006\u0004\b8\u00109\u001a\u0013\u0010<\u001a\u00020;*\u00020:H\u0002¢\u0006\u0004\b<\u0010=\u001a\u0013\u0010@\u001a\u00020?*\u00020>H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010C\u001a\u00020B*\u00020\u0014H\u0002¢\u0006\u0004\bC\u0010D\u001a\u0013\u0010F\u001a\u00020E*\u00020\u0014H\u0002¢\u0006\u0004\bF\u0010G\u001a\u0015\u0010J\u001a\u00020I*\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bJ\u0010K¨\u0006L"}, m122960d2 = {"Loo/q1;", "Ly12/e0;", "m", "(Loo/q1;)Ly12/e0;", "Lmd0/lv0;", "Li2/t;", "r", "(Lmd0/lv0;)I", "Loo/q1$f;", "Ly12/v0;", "o", "(Loo/q1$f;)Ly12/v0;", "Loo/i2$a;", "Ly12/a0;", "j", "(Loo/i2$a;)Ly12/a0;", "Lke/a2;", "Ly12/b0;", "l", "(Lke/a2;)Ly12/b0;", "", "Lmd0/um0;", "t", "(Ljava/lang/String;)Lmd0/um0;", "Loo/q1$e;", "Ly12/r0;", "n", "(Loo/q1$e;)Ly12/r0;", "Loo/d2$a;", "i", "(Loo/d2$a;)Ly12/a0;", "Lre/fu;", "Lmd3/a;", "p", "(Lre/fu;)Lmd3/a;", "Loo/q1$d;", "Ly12/m;", "d", "(Loo/q1$d;)Ly12/m;", "Loo/e$b;", "Ly12/p;", "e", "(Loo/e$b;)Ly12/p;", "Loo/u2$b;", "k", "(Loo/u2$b;)Ly12/a0;", "Loo/u2$a;", "Ly12/q;", PhoneLaunchActivity.TAG, "(Loo/u2$a;)Ly12/q;", "Loo/v2$a;", "Ly12/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/v2$a;)Ly12/g;", "Loo/v2$b;", "Ly12/r;", "g", "(Loo/v2$b;)Ly12/r;", "Loo/q1$a;", "Ly12/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loo/q1$a;)Ly12/k;", "Lge/r7$a;", "Ly12/w;", "h", "(Lge/r7$a;)Ly12/w;", "Lvb3/i;", "s", "(Ljava/lang/String;)Lvb3/i;", "Lvb3/b;", "q", "(Ljava/lang/String;)Lvb3/b;", "Loo/q1$c;", "Ly12/j;", "b", "(Loo/q1$c;)Ly12/j;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z12.k */
/* loaded from: classes19.dex */
public final class C86514k {

    /* compiled from: InfoSiteMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z12.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f357009a;

        static {
            int[] iArr = new int[lv0.values().length];
            try {
                iArr[lv0.f195298k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[lv0.f195299l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f357009a = iArr;
        }
    }

    /* renamed from: a */
    public static final ClientSideAnalytics m271490a(ExperimentalLinkAction.ClickEvent clickEvent) {
        return new ClientSideAnalytics(clickEvent.getClientSideAnalytics().getEventType(), clickEvent.getClientSideAnalytics().getLinkName(), clickEvent.getClientSideAnalytics().getReferrerId(), null, 8, null);
    }

    /* renamed from: b */
    public static final Descriptions m271491b(ExperimentalInfoSection.Descriptions descriptions) {
        List<String> listM123527n;
        ExperimentalInfoSectionDescriptions experimentalInfoSectionDescriptions;
        ExperimentalInfoSectionDescriptions experimentalInfoSectionDescriptions2;
        boolean showAsList = (descriptions == null || (experimentalInfoSectionDescriptions2 = descriptions.getExperimentalInfoSectionDescriptions()) == null) ? false : experimentalInfoSectionDescriptions2.getShowAsList();
        if (descriptions == null || (experimentalInfoSectionDescriptions = descriptions.getExperimentalInfoSectionDescriptions()) == null || (listM123527n = experimentalInfoSectionDescriptions.m181768b()) == null) {
            listM123527n = C41063f.m123527n();
        }
        return new Descriptions(showAsList, listM123527n);
    }

    /* renamed from: c */
    public static final EGDSStandardBadge m271492c(ExperimentalInfoSection.Badge badge) {
        EnumC77608b enumC77608bM271506q;
        EnumC77615i enumC77615iM271508s;
        String size = badge.getEgdsStandardBadge().getSize();
        if (size == null || (enumC77608bM271506q = m271506q(size)) == null) {
            enumC77608bM271506q = EnumC77608b.f316457k;
        }
        String theme = badge.getEgdsStandardBadge().getTheme();
        if (theme == null || (enumC77615iM271508s = m271508s(theme)) == null) {
            enumC77615iM271508s = EnumC77615i.f316544e;
        }
        String text = badge.getEgdsStandardBadge().getText();
        String accessibility = badge.getEgdsStandardBadge().getAccessibility();
        EgdsStandardBadge.Graphic graphic = badge.getEgdsStandardBadge().getGraphic();
        return new EGDSStandardBadge(enumC77608bM271506q, enumC77615iM271508s, text, accessibility, graphic != null ? m271497h(graphic) : null);
    }

    /* renamed from: d */
    public static final ExperimentalAction m271493d(ExperimentalInfoSection.Link link) {
        wt0 typeV2 = link.getExperimentalAction().getTypeV2();
        ExperimentalLink experimentalLinkM271494e = m271494e(link.getExperimentalAction().getData());
        ExperimentalAction.Analytics analytics = link.getExperimentalAction().getAnalytics();
        return new y12.ExperimentalAction(typeV2, experimentalLinkM271494e, analytics != null ? C86506c.m271465c(analytics) : null);
    }

    @NotNull
    /* renamed from: e */
    public static final ExperimentalLink m271494e(@NotNull ExperimentalAction.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        String text = data.getExperimentalLink().getText();
        return new ExperimentalLink(m271495f(data.getExperimentalLink().getAction()), data.getExperimentalLink().getDisabled(), m271500k(data.getExperimentalLink().getIcon()), data.getExperimentalLink().getIconPosition(), text);
    }

    /* renamed from: f */
    public static final y12.ExperimentalLinkAction m271495f(ExperimentalLink.Action action) {
        String url = action.getExperimentalLinkAction().getUrl();
        if (url == null) {
            url = "";
        }
        ExperimentalLinkAction.ClickEvent clickEvent = action.getExperimentalLinkAction().getClickEvent();
        ClientSideAnalytics clientSideAnalyticsM271490a = clickEvent != null ? m271490a(clickEvent) : null;
        ExperimentalLinkAction.Modal modal = action.getExperimentalLinkAction().getModal();
        return new y12.ExperimentalLinkAction(clientSideAnalyticsM271490a, modal != null ? m271496g(modal) : null, action.getExperimentalLinkAction().getTarget(), url);
    }

    /* renamed from: g */
    public static final ExperimentalModal m271496g(ExperimentalLinkAction.Modal modal) {
        return new ExperimentalModal(modal.getId(), modal.getQueryKey());
    }

    /* renamed from: h */
    public static final Graphic m271497h(EgdsStandardBadge.Graphic graphic) {
        Mark mark;
        Icon icon;
        EgdsStandardBadge.OnIcon onIcon = graphic.getOnIcon();
        y12.Mark mark2 = null;
        y12.Icon icon2 = (onIcon == null || (icon = onIcon.getIcon()) == null) ? null : new y12.Icon(icon.getId(), icon.getDescription(), icon.getSize(), icon.getSpotLight(), icon.getTheme(), icon.getTitle(), icon.getToken(), false);
        EgdsStandardBadge.OnMark onMark = graphic.getOnMark();
        if (onMark != null && (mark = onMark.getMark()) != null) {
            mark2 = new y12.Mark(mark.getDescription(), mark.getToken(), mark.getMarkSize());
        }
        return new Graphic(icon2, mark2);
    }

    /* renamed from: i */
    public static final y12.Icon m271498i(ExperimentalInfoSectionSubTitle.Icon icon) {
        if (icon == null) {
            return null;
        }
        return new y12.Icon(icon.getIcon().getId(), icon.getIcon().getDescription(), icon.getIcon().getSize(), icon.getIcon().getSpotLight(), icon.getIcon().getTheme(), icon.getIcon().getTitle(), icon.getIcon().getToken(), false);
    }

    /* renamed from: j */
    public static final y12.Icon m271499j(ExperimentalInfoSectionTitle.Icon icon) {
        if (icon == null) {
            return null;
        }
        return new y12.Icon(icon.getIcon().getId(), icon.getIcon().getDescription(), icon.getIcon().getSize(), icon.getIcon().getSpotLight(), icon.getIcon().getTheme(), icon.getIcon().getTitle(), icon.getIcon().getToken(), false);
    }

    /* renamed from: k */
    public static final y12.Icon m271500k(ExperimentalLink.Icon icon) {
        if (icon == null) {
            return null;
        }
        return new y12.Icon(icon.getIcon().getId(), icon.getIcon().getDescription(), icon.getIcon().getSize(), icon.getIcon().getSpotLight(), icon.getIcon().getTheme(), icon.getIcon().getTitle(), icon.getIcon().getToken(), false);
    }

    /* renamed from: l */
    public static final Illustration m271501l(ke.Illustration illustration) {
        if (illustration == null) {
            return null;
        }
        return new Illustration(illustration.getUrl(), illustration.getId(), illustration.getDescription(), illustration.getEgdsElementId());
    }

    @NotNull
    /* renamed from: m */
    public static final InfoSectionConfig m271502m(@NotNull ExperimentalInfoSection experimentalInfoSection) {
        ArrayList arrayList;
        List listM123527n;
        List listM123527n2;
        Intrinsics.checkNotNullParameter(experimentalInfoSection, "<this>");
        ExperimentalInfoSection.Title title = experimentalInfoSection.getTitle();
        Title titleM271504o = title != null ? m271504o(title) : null;
        List<ExperimentalInfoSection.SubTitle> listM181705e = experimentalInfoSection.m181705e();
        if (listM181705e != null) {
            List<ExperimentalInfoSection.SubTitle> list = listM181705e;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m271503n((ExperimentalInfoSection.SubTitle) it.next()));
            }
        } else {
            arrayList = null;
        }
        Descriptions descriptionsM271491b = m271491b(experimentalInfoSection.getDescriptions());
        ExperimentalInfoSection.Badge badge = experimentalInfoSection.getBadge();
        EGDSStandardBadge eGDSStandardBadgeM271492c = badge != null ? m271492c(badge) : null;
        List<ExperimentalInfoSection.Link> listM181704d = experimentalInfoSection.m181704d();
        if (listM181704d != null) {
            List<ExperimentalInfoSection.Link> list2 = listM181704d;
            listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                listM123527n.add(m271493d((ExperimentalInfoSection.Link) it4.next()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        List list3 = listM123527n;
        List<ExperimentalInfoSection.Button> listM181702b = experimentalInfoSection.m181702b();
        if (listM181702b != null) {
            List<ExperimentalInfoSection.Button> list4 = listM181702b;
            listM123527n2 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it5 = list4.iterator();
            while (it5.hasNext()) {
                listM123527n2.add(C86506c.m271466d((ExperimentalInfoSection.Button) it5.next()));
            }
        } else {
            listM123527n2 = C41063f.m123527n();
        }
        return new InfoSectionConfig(titleM271504o, arrayList, eGDSStandardBadgeM271492c, list3, descriptionsM271491b, listM123527n2);
    }

    /* renamed from: n */
    public static final SubTitle m271503n(ExperimentalInfoSection.SubTitle subTitle) {
        ke.Illustration illustration;
        ExperimentalInfoSectionSubTitle.Text text = subTitle.getExperimentalInfoSectionSubTitle().getText();
        EgdsStylizedTextFragment egdsStylizedTextFragment = text != null ? text.getEgdsStylizedTextFragment() : null;
        String text2 = egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getText() : null;
        if (text2 == null) {
            text2 = "";
        }
        String str = text2;
        AbstractC52073a abstractC52073aM271505p = egdsStylizedTextFragment != null ? m271505p(egdsStylizedTextFragment) : null;
        lv0 overflowV2 = subTitle.getExperimentalInfoSectionSubTitle().getOverflowV2();
        Integer linesToDisplay = subTitle.getExperimentalInfoSectionSubTitle().getLinesToDisplay();
        ExperimentalInfoSectionSubTitle.Icon icon = subTitle.getExperimentalInfoSectionSubTitle().getIcon();
        y12.Icon iconM271498i = icon != null ? m271498i(icon) : null;
        ExperimentalInfoSectionSubTitle.Illustration illustration2 = subTitle.getExperimentalInfoSectionSubTitle().getIllustration();
        return new SubTitle(str, linesToDisplay, abstractC52073aM271505p, overflowV2, iconM271498i, (illustration2 == null || (illustration = illustration2.getIllustration()) == null) ? null : m271501l(illustration), egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getAccessibility() : null);
    }

    /* renamed from: o */
    public static final Title m271504o(ExperimentalInfoSection.Title title) {
        ke.Illustration illustration;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        EgdsStylizedTextFragment egdsStylizedTextFragment2;
        ExperimentalInfoSectionTitle experimentalInfoSectionTitle = title.getExperimentalInfoSectionTitle();
        lv0 overflowV2 = experimentalInfoSectionTitle.getOverflowV2();
        Integer linesToDisplay = experimentalInfoSectionTitle.getLinesToDisplay();
        ExperimentalInfoSectionTitle.Text text = experimentalInfoSectionTitle.getText();
        Illustration illustrationM271501l = null;
        String text2 = (text == null || (egdsStylizedTextFragment2 = text.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment2.getText();
        if (text2 == null) {
            text2 = "";
        }
        ExperimentalInfoSectionTitle.Text text3 = experimentalInfoSectionTitle.getText();
        um0 um0VarM271509t = m271509t((text3 == null || (egdsStylizedTextFragment = text3.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment.getSize());
        ExperimentalInfoSectionTitle.Icon icon = experimentalInfoSectionTitle.getIcon();
        y12.Icon iconM271499j = icon != null ? m271499j(icon) : null;
        ExperimentalInfoSectionTitle.Illustration illustration2 = experimentalInfoSectionTitle.getIllustration();
        if (illustration2 != null && (illustration = illustration2.getIllustration()) != null) {
            illustrationM271501l = m271501l(illustration);
        }
        return new Title(text2, linesToDisplay, um0VarM271509t, overflowV2, iconM271499j, illustrationM271501l);
    }

    /* renamed from: p */
    public static final AbstractC52073a m271505p(EgdsStylizedTextFragment egdsStylizedTextFragment) {
        String text = egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getText() : null;
        if (text == null) {
            text = "";
        }
        return C62919e0.m195863j(new EgdsStylizedText(text, egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getTheme() : null, egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getWeight() : null, egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getSize() : null), null, 0, 3, null);
    }

    /* renamed from: q */
    public static final EnumC77608b m271506q(String str) {
        return Intrinsics.m123810e(str, "SMALL") ? EnumC77608b.f316456j : Intrinsics.m123810e(str, "LARGE") ? EnumC77608b.f316457k : EnumC77608b.f316456j;
    }

    /* renamed from: r */
    public static final int m271507r(lv0 lv0Var) {
        int i14 = lv0Var == null ? -1 : a.f357009a[lv0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? C33529t.INSTANCE.m99604b() : C33529t.INSTANCE.m99605c() : C33529t.INSTANCE.m99603a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: s */
    public static final EnumC77615i m271508s(String str) {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -290659282:
                if (lowerCase.equals("featured")) {
                    return EnumC77615i.f316547h;
                }
                break;
            case 3237038:
                if (lowerCase.equals("info")) {
                    return EnumC77615i.f316546g;
                }
                break;
            case 93997959:
                if (lowerCase.equals("brand")) {
                    return EnumC77615i.f316548i;
                }
                break;
            case 747805177:
                if (lowerCase.equals("positive")) {
                    return EnumC77615i.f316550k;
                }
                break;
            case 1124446108:
                if (lowerCase.equals("warning")) {
                    return EnumC77615i.f316549j;
                }
                break;
            case 1189352828:
                if (lowerCase.equals("emphasis")) {
                    return EnumC77615i.f316545f;
                }
                break;
            case 1312628413:
                if (lowerCase.equals("standard")) {
                    return EnumC77615i.f316544e;
                }
                break;
        }
        return EnumC77615i.f316544e;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: t */
    public static final um0 m271509t(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        return um0.f202300g;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        return um0.f202301h;
                    }
                    break;
                case 51:
                    if (str.equals(Constants.PROMOTION_ID)) {
                        return um0.f202302i;
                    }
                    break;
                case 52:
                    if (str.equals("4")) {
                        return um0.f202303j;
                    }
                    break;
                case 53:
                    if (str.equals("5")) {
                        return um0.f202304k;
                    }
                    break;
                case 54:
                    if (str.equals("6")) {
                        return um0.f202305l;
                    }
                    break;
                case 55:
                    if (str.equals("7")) {
                        return um0.f202306m;
                    }
                    break;
                case 56:
                    if (str.equals("8")) {
                        return um0.f202307n;
                    }
                    break;
            }
        }
        return um0.f202303j;
    }
}
