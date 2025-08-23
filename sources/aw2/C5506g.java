package aw2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw2.InterfaceC5496e;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import e60.TripsUIActionCountToggle;
import e60.TripsUIItemCardCommentActionCount;
import e60.TripsUIItemCardVoteActionCount;
import java.util.ArrayList;
import java.util.List;
import kb2.C39076i1;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p275h1.ColorPainter;
import t50.TripsUIActionCount;
import za2.C86982b;
import za2.ClientSideAnalytics;

/* compiled from: TripItemCommentsAndVotes.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"", "Law2/a;", "commentsAndVotes", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "e", "(Ljava/util/List;)Ljava/util/List;", "Law2/t;", "iconProvider", "Law2/e;", "g", "(Ljava/util/List;Law2/t;)Ljava/util/List;", "Le60/z2;", "votes", PhoneLaunchActivity.TAG, "(Le60/z2;Law2/t;)Law2/e;", "Le60/v1;", "comments", "d", "(Le60/v1;Law2/t;)Law2/e;", "Le60/r$a;", "Lza2/a;", "h", "(Le60/r$a;)Lza2/a;", "Le60/r$c;", "i", "(Le60/r$c;)Lza2/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.g */
/* loaded from: classes2.dex */
public final class C5506g {
    /* renamed from: b */
    public static final void m25377b(@NotNull final List<CommentsAndVote> commentsAndVotes, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(commentsAndVotes, "commentsAndVotes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1677348956);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(commentsAndVotes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1677348956, i16, -1, "com.eg.shareduicomponents.trips.tripItems.TripItemCommentAndVote (TripItemCommentsAndVotes.kt:33)");
            }
            List<InterfaceC5496e> listM25382g = m25382g(commentsAndVotes, C5491d.INSTANCE.m25255a(m25380e(commentsAndVotes), interfaceC3048aMo12172C, 48));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1049859040);
            for (InterfaceC5496e interfaceC5496e : listM25382g) {
                if (interfaceC5496e instanceof InterfaceC5496e.Votes) {
                    interfaceC3048aMo12172C.mo12271u(-501756111);
                    C5576x.m25551d(C5576x.m25557j((InterfaceC5496e.Votes) interfaceC5496e, null, interfaceC3048aMo12172C, 0, 2), null, interfaceC3048aMo12172C, 0, 2);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(interfaceC5496e instanceof InterfaceC5496e.Comments)) {
                        interfaceC3048aMo12172C.mo12271u(-501757996);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-501751190);
                    C5556s.m25532q((InterfaceC5496e.Comments) interfaceC5496e, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5506g.m25378c(commentsAndVotes, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m25378c(List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25377b(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC5496e m25379d(@NotNull TripsUIItemCardCommentActionCount comments, @NotNull InterfaceC5560t iconProvider) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(iconProvider, "iconProvider");
        InterfaceC5496e.Comments.CommentsSheet commentsSheet = new InterfaceC5496e.Comments.CommentsSheet(comments.getSheet().getTripsUICommentsAndVotesSheet().getPrimer().getTripsUICommentsAndVotesSheetPrimer(), comments.getSheet().getTripsUICommentsAndVotesSheet().getToolbar().getTripsUICommentsAndVotesSheetToolbar(), comments.getSheet().getTripsUICommentsAndVotesSheet().getFallback().getTripsUICommentsAndVotesFailureResponse());
        TripsUIActionCount tripsUIActionCount = comments.getTrigger().getTripsUIActionCount();
        String id4 = tripsUIActionCount.getId();
        String accessibility = tripsUIActionCount.getAccessibility();
        String timestamp = tripsUIActionCount.getTimestamp();
        int count = tripsUIActionCount.getCount();
        AbstractC31158c abstractC31158c = iconProvider.get(tripsUIActionCount.getIcon().getIcon().getToken());
        ClientSideAnalytics clientSideAnalyticsM116693a = C39076i1.m116693a(tripsUIActionCount.getAnalytics().getClientSideAnalytics());
        TripsUIActionCount.ImpressionAnalytics impressionAnalytics = tripsUIActionCount.getImpressionAnalytics();
        return new InterfaceC5496e.Comments(commentsSheet, new InterfaceC5496e.Comments.Action(id4, accessibility, timestamp, count, abstractC31158c, clientSideAnalyticsM116693a, (impressionAnalytics == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) ? null : C86982b.m272984e(clientSideImpressionEventAnalytics)));
    }

    @NotNull
    /* renamed from: e */
    public static final List<String> m25380e(@NotNull List<CommentsAndVote> commentsAndVotes) {
        TripsUIItemCardCommentActionCount.Trigger trigger;
        TripsUIActionCount tripsUIActionCount;
        TripsUIActionCount.Icon icon;
        Icon icon2;
        String token;
        TripsUIItemCardVoteActionCount.Toggle toggle;
        TripsUIActionCountToggle tripsUIActionCountToggle;
        Intrinsics.checkNotNullParameter(commentsAndVotes, "commentsAndVotes");
        ArrayList arrayList = new ArrayList();
        for (CommentsAndVote commentsAndVote : commentsAndVotes) {
            List listM123516c = C41062e.m123516c();
            TripsUIItemCardVoteActionCount votesActionCount = commentsAndVote.getVotesActionCount();
            if (votesActionCount != null && (toggle = votesActionCount.getToggle()) != null && (tripsUIActionCountToggle = toggle.getTripsUIActionCountToggle()) != null) {
                listM123516c.add(tripsUIActionCountToggle.getCheckedIcon().getIcon().getToken());
                listM123516c.add(tripsUIActionCountToggle.getUncheckedIcon().getIcon().getToken());
            }
            TripsUIItemCardCommentActionCount commentActionCount = commentsAndVote.getCommentActionCount();
            if (commentActionCount != null && (trigger = commentActionCount.getTrigger()) != null && (tripsUIActionCount = trigger.getTripsUIActionCount()) != null && (icon = tripsUIActionCount.getIcon()) != null && (icon2 = icon.getIcon()) != null && (token = icon2.getToken()) != null) {
                listM123516c.add(token);
            }
            C41068k.m123544E(arrayList, C41062e.m123514a(listM123516c));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC5496e m25381f(@NotNull TripsUIItemCardVoteActionCount votes, @NotNull InterfaceC5560t iconProvider) {
        Intrinsics.checkNotNullParameter(votes, "votes");
        Intrinsics.checkNotNullParameter(iconProvider, "iconProvider");
        boolean checked = votes.getToggle().getTripsUIActionCountToggle().getChecked();
        int checkedCount = votes.getToggle().getTripsUIActionCountToggle().getCheckedCount();
        ClientSideAnalytics clientSideAnalyticsM25383h = m25383h(votes.getToggle().getTripsUIActionCountToggle().getCheckedAnalytics());
        String checkedAccessibility = votes.getToggle().getTripsUIActionCountToggle().getCheckedAccessibility();
        AbstractC31158c colorPainter = iconProvider.get(votes.getToggle().getTripsUIActionCountToggle().getCheckedIcon().getIcon().getToken());
        if (colorPainter == null) {
            colorPainter = new ColorPainter(Color.INSTANCE.m13137g(), null);
        }
        InterfaceC5496e.Votes.Vote vote = new InterfaceC5496e.Votes.Vote(checkedCount, colorPainter, checkedAccessibility, clientSideAnalyticsM25383h);
        int uncheckedCount = votes.getToggle().getTripsUIActionCountToggle().getUncheckedCount();
        ClientSideAnalytics clientSideAnalyticsM25384i = m25384i(votes.getToggle().getTripsUIActionCountToggle().getUncheckedAnalytics());
        String uncheckedAccessibility = votes.getToggle().getTripsUIActionCountToggle().getUncheckedAccessibility();
        AbstractC31158c colorPainter2 = iconProvider.get(votes.getToggle().getTripsUIActionCountToggle().getUncheckedIcon().getIcon().getToken());
        if (colorPainter2 == null) {
            colorPainter2 = new ColorPainter(Color.INSTANCE.m13137g(), null);
        }
        return new InterfaceC5496e.Votes(checked, vote, new InterfaceC5496e.Votes.Vote(uncheckedCount, colorPainter2, uncheckedAccessibility, clientSideAnalyticsM25384i), new InterfaceC5496e.Votes.Vote.Action(votes.getAction().getTripsUIVoteAction().getItemId(), votes.getAction().getTripsUIVoteAction().getTripId()));
    }

    @NotNull
    /* renamed from: g */
    public static final List<InterfaceC5496e> m25382g(@NotNull List<CommentsAndVote> list, @NotNull InterfaceC5560t iconProvider) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(iconProvider, "iconProvider");
        ArrayList arrayList = new ArrayList();
        for (CommentsAndVote commentsAndVote : list) {
            TripsUIItemCardVoteActionCount votesActionCount = commentsAndVote.getVotesActionCount();
            if (votesActionCount != null) {
                arrayList.add(m25381f(votesActionCount, iconProvider));
            }
            TripsUIItemCardCommentActionCount commentActionCount = commentsAndVote.getCommentActionCount();
            if (commentActionCount != null) {
                arrayList.add(m25379d(commentActionCount, iconProvider));
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static final ClientSideAnalytics m25383h(TripsUIActionCountToggle.CheckedAnalytics checkedAnalytics) {
        return C39076i1.m116693a(checkedAnalytics.getClientSideAnalytics());
    }

    /* renamed from: i */
    public static final ClientSideAnalytics m25384i(TripsUIActionCountToggle.UncheckedAnalytics uncheckedAnalytics) {
        return C39076i1.m116693a(uncheckedAnalytics.getClientSideAnalytics());
    }
}
