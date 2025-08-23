package r12;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p353jl.TriviaHowToQuery;
import p410ll.AppGrowthButton;
import p410ll.AppGrowthTextIconLinkListItem;
import p410ll.AppGrowthUIAction;
import p410ll.EGDSTextIconListItem;
import qr1.C62963h;
import re.IconFragment;

/* compiled from: SweepstakesHowToPlayExtensions.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ljl/h$f;", "Landroid/content/Context;", "context", "Lr12/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljl/h$f;Landroid/content/Context;)Lr12/f;", "", "Ljl/h$h;", "Lr12/c;", "b", "(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;", "Lre/kx;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/kx;Landroid/content/Context;)Ljava/lang/Integer;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r12.g */
/* loaded from: classes19.dex */
public final class C63564g {
    /* renamed from: a */
    public static final Integer m197921a(IconFragment iconFragment, Context context) {
        return C62963h.m195971l(iconFragment.getId(), context, "icon__");
    }

    /* renamed from: b */
    public static final List<Instruction> m197922b(List<TriviaHowToQuery.ListItem> list, Context context) {
        EGDSTextIconListItem.Icon icon;
        IconFragment iconFragment;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EGDSTextIconListItem eGDSTextIconListItem = ((TriviaHowToQuery.ListItem) it.next()).getEGDSTextIconListItem();
            Integer numM197921a = (eGDSTextIconListItem == null || (icon = eGDSTextIconListItem.getIcon()) == null || (iconFragment = icon.getIconFragment()) == null) ? null : m197921a(iconFragment, context);
            Instruction instruction = numM197921a != null ? new Instruction(eGDSTextIconListItem.getText(), eGDSTextIconListItem.getSubText(), numM197921a.intValue()) : null;
            if (instruction != null) {
                arrayList.add(instruction);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final SweepstakesHowToPlayData m197923c(TriviaHowToQuery.Data data, @NotNull Context context) {
        TriviaHowToQuery.TriviaHowTo triviaHowTo;
        String heading;
        List<Instruction> listM197922b;
        AppGrowthButton appGrowthButton;
        String primary;
        AppGrowthButton.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        AppGrowthTextIconLinkListItem.UiAction uiAction;
        AppGrowthUIAction appGrowthUIAction;
        AppGrowthUIAction.ClientSideAnalytics clientSideAnalytics2;
        ClientSideAnalytics clientSideAnalytics3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (data == null || (triviaHowTo = data.getTriviaHowTo()) == null || (heading = triviaHowTo.getHeading()) == null || (listM197922b = m197922b(data.getTriviaHowTo().getInstructions().m110772a(), context)) == null || (primary = (appGrowthButton = data.getTriviaHowTo().getActionStart().getAppGrowthButton()).getPrimary()) == null || (analytics = appGrowthButton.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return null;
        }
        ClientSideAnalytics clientSideAnalytics4 = data.getTriviaHowTo().getClientSideAnalytics().getClientSideAnalytics();
        TriviaHowToQuery.CloseAction closeAction = data.getTriviaHowTo().getCloseAction();
        AppGrowthTextIconLinkListItem appGrowthTextIconLinkListItem = closeAction != null ? closeAction.getAppGrowthTextIconLinkListItem() : null;
        if (appGrowthTextIconLinkListItem == null || (uiAction = appGrowthTextIconLinkListItem.getUiAction()) == null || (appGrowthUIAction = uiAction.getAppGrowthUIAction()) == null || (clientSideAnalytics2 = appGrowthUIAction.getClientSideAnalytics()) == null || (clientSideAnalytics3 = clientSideAnalytics2.getClientSideAnalytics()) == null) {
            return null;
        }
        return new SweepstakesHowToPlayData(heading, primary, listM197922b, new Analytics(clientSideAnalytics4, clientSideAnalytics, clientSideAnalytics3));
    }
}
