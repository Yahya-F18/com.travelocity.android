package com.expedia.bookings.data.sdui;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.Coords;
import com.expedia.bookings.data.Range;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.search.SDUIShoppingSearchCriteria;
import com.expedia.bookings.data.sdui.trips.SDUIPropertyRoom;
import com.expedia.bookings.data.sdui.trips.SDUITripsCardState;
import ie.RangeValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import ke.HttpURI;
import ke.Image;
import ke.Mark;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.DateInput;
import md0.DateRangeInput;
import md0.DateTimeInput;
import md0.PropertyRoomInput;
import md0.kt3;
import md0.ox1;
import md0.vh1;
import md0.wh1;
import md0.zs3;
import org.jetbrains.annotations.NotNull;
import p289hf.BooleanValue;
import p289hf.DateValue;
import p289hf.NumberValue;
import p289hf.SelectedValue;
import p289hf.ShoppingSearchCriteria;
import p380kf.UiAction;
import p415lq.UIGraphicFragment;
import p587rx.PackagePriceLineText;
import p587rx.PriceLineText;
import p813zj.Coordinates;
import s30.TripsMapData;
import s30.TripsSlimCard;

/* compiled from: SDUIExtensions.kt */
@Metadata(m122959d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0006¢\u0006\u0004\b\u0002\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0016\u001a\u00020\u0015*\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u001a\u001a\u00020\u0019*\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001e\u001a\u00020\u001d*\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010!\u001a\u00020\u001d*\u00020 ¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010%\u001a\u00020$*\u00020#¢\u0006\u0004\b%\u0010&\u001a\u0011\u0010)\u001a\u00020(*\u00020'¢\u0006\u0004\b)\u0010*\u001a\u0011\u0010-\u001a\u00020,*\u00020+¢\u0006\u0004\b-\u0010.\u001a\u0011\u00101\u001a\u000200*\u00020/¢\u0006\u0004\b1\u00102\u001a\u0011\u00105\u001a\u000204*\u000203¢\u0006\u0004\b5\u00106\u001a\u0011\u00107\u001a\u000203*\u000204¢\u0006\u0004\b7\u00108\u001a\u0013\u0010;\u001a\u0004\u0018\u00010:*\u000209¢\u0006\u0004\b;\u0010<\u001a\u0013\u0010=\u001a\u0004\u0018\u000109*\u00020:¢\u0006\u0004\b=\u0010>\u001a\u0011\u0010@\u001a\u00020?*\u00020$¢\u0006\u0004\b@\u0010A\u001a\u0011\u0010C\u001a\u00020B*\u00020$¢\u0006\u0004\bC\u0010D\u001a\u0011\u0010G\u001a\u00020F*\u00020E¢\u0006\u0004\bG\u0010H\u001a\u0011\u0010K\u001a\u00020J*\u00020I¢\u0006\u0004\bK\u0010L\u001a\u0011\u0010O\u001a\u00020N*\u00020M¢\u0006\u0004\bO\u0010P¨\u0006Q"}, m122960d2 = {"Lrx/mc$c;", "Lcom/expedia/bookings/data/sdui/SDUIGraphic;", "toSDUIGraphic", "(Lrx/mc$c;)Lcom/expedia/bookings/data/sdui/SDUIGraphic;", "Lrx/a9$c;", "(Lrx/a9$c;)Lcom/expedia/bookings/data/sdui/SDUIGraphic;", "Ls30/qm$d;", "(Ls30/qm$d;)Lcom/expedia/bookings/data/sdui/SDUIGraphic;", "Lke/n2;", "Lcom/expedia/bookings/data/sdui/SDUIMark;", "toSDUIMark", "(Lke/n2;)Lcom/expedia/bookings/data/sdui/SDUIMark;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "toSDUIIcon", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;)Lcom/expedia/bookings/data/sdui/SDUIIcon;", "Ls30/qm$g;", "Lcom/expedia/bookings/data/sdui/SDUIIllustration;", "toSDUIIllustration", "(Ls30/qm$g;)Lcom/expedia/bookings/data/sdui/SDUIIllustration;", "Lke/c2;", "Lcom/expedia/bookings/data/sdui/SDUIImage;", "toSDUIImage", "(Lke/c2;)Lcom/expedia/bookings/data/sdui/SDUIImage;", "Lmd0/zs3;", "Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", "toSDUIViewWidth", "(Lmd0/zs3;)Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", "Lzj/n;", "Lcom/expedia/bookings/data/Coords;", "toCoords", "(Lzj/n;)Lcom/expedia/bookings/data/Coords;", "Ls30/fe;", "coordinates", "(Ls30/fe;)Lcom/expedia/bookings/data/Coords;", "Lke/z;", "Lcom/expedia/bookings/data/sdui/SDUIDate;", "toSDUIDate", "(Lke/z;)Lcom/expedia/bookings/data/sdui/SDUIDate;", "Lkf/a;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "toSDUIAnalytics", "(Lkf/a;)Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "Lhf/f0;", "Lcom/expedia/bookings/data/sdui/search/SDUIShoppingSearchCriteria;", "toSDUIShoppingCriteria", "(Lhf/f0;)Lcom/expedia/bookings/data/sdui/search/SDUIShoppingSearchCriteria;", "Lmd0/kt3;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;", "toSDUITripsCardState", "(Lmd0/kt3;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardState;", "Lmd0/wh1;", "Lcom/expedia/bookings/data/sdui/SDUIIconTheme;", "toSDUIIconTheme", "(Lmd0/wh1;)Lcom/expedia/bookings/data/sdui/SDUIIconTheme;", "toIconTheme", "(Lcom/expedia/bookings/data/sdui/SDUIIconTheme;)Lmd0/wh1;", "Lmd0/vh1;", "Lcom/expedia/bookings/data/sdui/SDUISpotlight;", "toSDUIIconSpotlight", "(Lmd0/vh1;)Lcom/expedia/bookings/data/sdui/SDUISpotlight;", "toIconSpotlight", "(Lcom/expedia/bookings/data/sdui/SDUISpotlight;)Lmd0/vh1;", "Lmd0/fc0;", "toDateInput", "(Lcom/expedia/bookings/data/sdui/SDUIDate;)Lmd0/fc0;", "Lmd0/oc0;", "toDateTimeInput", "(Lcom/expedia/bookings/data/sdui/SDUIDate;)Lmd0/oc0;", "Lcom/expedia/bookings/data/sdui/SDUIDateRange;", "Lmd0/lc0;", "toDateRangeInput", "(Lcom/expedia/bookings/data/sdui/SDUIDateRange;)Lmd0/lc0;", "Lcom/expedia/bookings/data/sdui/trips/SDUIPropertyRoom;", "Lmd0/u23;", "toPropertyRoomInput", "(Lcom/expedia/bookings/data/sdui/trips/SDUIPropertyRoom;)Lmd0/u23;", "Lmd0/ox1;", "Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "toSDUILayoutTheme", "(Lmd0/ox1;)Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIExtensionsKt {

    /* compiled from: SDUIExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[kt3.values().length];
            try {
                iArr[kt3.f194559g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[wh1.values().length];
            try {
                iArr2[wh1.positive.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[wh1.negative.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[wh1.emphasis.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[wh1.f368260default.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[wh1.inverse.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SDUIIconTheme.values().length];
            try {
                iArr3[SDUIIconTheme.POSITIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[SDUIIconTheme.NEGATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[SDUIIconTheme.EMPHASIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[SDUIIconTheme.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[SDUIIconTheme.INVERSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[vh1.values().length];
            try {
                iArr4[vh1.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[vh1.POSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[vh1.STANDARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[vh1.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[SDUISpotlight.values().length];
            try {
                iArr5[SDUISpotlight.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr5[SDUISpotlight.POSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr5[SDUISpotlight.STANDARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr5[SDUISpotlight.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[ox1.values().length];
            try {
                iArr6[ox1.f197325h.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr6[ox1.f197324g.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr6[ox1.f197326i.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    @NotNull
    public static final Coords coordinates(@NotNull TripsMapData c67326fe) {
        Intrinsics.checkNotNullParameter(c67326fe, "<this>");
        return toCoords(c67326fe.getCenter().getCoordinates());
    }

    @NotNull
    public static final Coords toCoords(@NotNull Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "<this>");
        return new Coords(coordinates.getLatitude(), coordinates.getLongitude());
    }

    @NotNull
    public static final DateInput toDateInput(@NotNull SDUIDate sDUIDate) {
        Intrinsics.checkNotNullParameter(sDUIDate, "<this>");
        return new DateInput(sDUIDate.getDay(), sDUIDate.getMonth(), sDUIDate.getYear());
    }

    @NotNull
    public static final DateRangeInput toDateRangeInput(@NotNull SDUIDateRange sDUIDateRange) {
        Intrinsics.checkNotNullParameter(sDUIDateRange, "<this>");
        return new DateRangeInput(toDateInput(sDUIDateRange.getEnd()), toDateInput(sDUIDateRange.getStart()));
    }

    @NotNull
    public static final DateTimeInput toDateTimeInput(@NotNull SDUIDate sDUIDate) {
        Intrinsics.checkNotNullParameter(sDUIDate, "<this>");
        return new DateTimeInput(sDUIDate.getDay(), 0, 0, sDUIDate.getMonth(), 0, sDUIDate.getYear());
    }

    public static final vh1 toIconSpotlight(@NotNull SDUISpotlight sDUISpotlight) {
        Intrinsics.checkNotNullParameter(sDUISpotlight, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$4[sDUISpotlight.ordinal()];
        if (i14 == 1) {
            return vh1.INFO;
        }
        if (i14 == 2) {
            return vh1.POSITIVE;
        }
        if (i14 == 3) {
            return vh1.STANDARD;
        }
        if (i14 == 4) {
            return vh1.WARNING;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final wh1 toIconTheme(@NotNull SDUIIconTheme sDUIIconTheme) {
        Intrinsics.checkNotNullParameter(sDUIIconTheme, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$2[sDUIIconTheme.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? wh1.UNKNOWN__ : wh1.inverse : wh1.f368260default : wh1.emphasis : wh1.negative : wh1.positive;
    }

    @NotNull
    public static final PropertyRoomInput toPropertyRoomInput(@NotNull SDUIPropertyRoom sDUIPropertyRoom) {
        Intrinsics.checkNotNullParameter(sDUIPropertyRoom, "<this>");
        return new PropertyRoomInput(sDUIPropertyRoom.getChildAges(), sDUIPropertyRoom.getNumberOfAdults(), null, 4, null);
    }

    @NotNull
    public static final SDUIAnalytics toSDUIAnalytics(@NotNull UiAction c40360a) {
        Intrinsics.checkNotNullParameter(c40360a, "<this>");
        return SDUIAnalyticsExtensionsKt.toSDUIAnalytics(c40360a.getAnalytics().getClientSideAnalytics());
    }

    @NotNull
    public static final SDUIDate toSDUIDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new SDUIDate(date.getDay(), date.getMonth(), date.getYear());
    }

    @NotNull
    public static final SDUIGraphic toSDUIGraphic(@NotNull PriceLineText.Graphic cVar) {
        Mark markM140737c;
        Icon iconM140730a;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        UIGraphicFragment.OnIcon aVarM140726c = cVar.getUIGraphicFragment().getOnIcon();
        SDUIIcon sDUIIcon = (aVarM140726c == null || (iconM140730a = aVarM140726c.getIcon()) == null) ? null : toSDUIIcon(iconM140730a);
        UIGraphicFragment.OnMark cVarM140728e = cVar.getUIGraphicFragment().getOnMark();
        return new SDUIGraphic(sDUIIcon, (cVarM140728e == null || (markM140737c = cVarM140728e.getMark()) == null) ? null : toSDUIMark(markM140737c), null);
    }

    @NotNull
    public static final SDUIIcon toSDUIIcon(@NotNull Icon icon) {
        String description;
        Intrinsics.checkNotNullParameter(icon, "<this>");
        String title = icon.getTitle();
        if (title == null || title.length() == 0) {
            description = icon.getDescription();
        } else {
            description = icon.getTitle();
            if (description == null) {
                description = "";
            }
        }
        String str = description;
        String id4 = icon.getId();
        wh1 theme = icon.getTheme();
        SDUIIconTheme sDUIIconTheme = theme != null ? toSDUIIconTheme(theme) : null;
        String token = icon.getToken();
        vh1 spotLight = icon.getSpotLight();
        return new SDUIIcon(id4, str, sDUIIconTheme, token, spotLight != null ? toSDUIIconSpotlight(spotLight) : null);
    }

    public static final SDUISpotlight toSDUIIconSpotlight(@NotNull vh1 vh1Var) {
        Intrinsics.checkNotNullParameter(vh1Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$3[vh1Var.ordinal()];
        if (i14 == 1) {
            return SDUISpotlight.INFO;
        }
        if (i14 == 2) {
            return SDUISpotlight.POSITIVE;
        }
        if (i14 == 3) {
            return SDUISpotlight.STANDARD;
        }
        if (i14 != 4) {
            return null;
        }
        return SDUISpotlight.WARNING;
    }

    @NotNull
    public static final SDUIIconTheme toSDUIIconTheme(@NotNull wh1 wh1Var) {
        Intrinsics.checkNotNullParameter(wh1Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$1[wh1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? SDUIIconTheme.UNKNOWN : SDUIIconTheme.INVERSE : SDUIIconTheme.DEFAULT : SDUIIconTheme.EMPHASIS : SDUIIconTheme.NEGATIVE : SDUIIconTheme.POSITIVE;
    }

    @NotNull
    public static final SDUIIllustration toSDUIIllustration(@NotNull TripsSlimCard.OnIllustration gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return new SDUIIllustration(gVar.getDescription(), gVar.getId(), gVar.getLink());
    }

    @NotNull
    public static final SDUIImage toSDUIImage(@NotNull Image c40140c2) {
        Intrinsics.checkNotNullParameter(c40140c2, "<this>");
        return new SDUIImage(c40140c2.m120543g(), c40140c2.m120541e());
    }

    @NotNull
    public static final SDUILayoutTheme toSDUILayoutTheme(@NotNull ox1 ox1Var) {
        Intrinsics.checkNotNullParameter(ox1Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$5[ox1Var.ordinal()];
        if (i14 == 1) {
            return SDUILayoutTheme.DEFAULT;
        }
        if (i14 == 2) {
            return SDUILayoutTheme.ADAPTIVE;
        }
        if (i14 == 3) {
            return SDUILayoutTheme.UNKNOWN;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final SDUIMark toSDUIMark(@NotNull Mark mark) {
        HttpURI httpURI;
        Intrinsics.checkNotNullParameter(mark, "<this>");
        String description = mark.getDescription();
        String token = mark.getToken();
        Mark.Url url = mark.getUrl();
        return new SDUIMark(description, token, (url == null || (httpURI = url.getHttpURI()) == null) ? null : new SDUIUri.Http(httpURI.getValue(), httpURI.getRelativePath()));
    }

    @NotNull
    public static final SDUIShoppingSearchCriteria toSDUIShoppingCriteria(@NotNull ShoppingSearchCriteria c31988f0) {
        List listM123527n;
        List listM123527n2;
        List listM123527n3;
        List listM123527n4;
        Intrinsics.checkNotNullParameter(c31988f0, "<this>");
        List<ShoppingSearchCriteria.Boolean> listM94712a = c31988f0.m94712a();
        List listM123527n5 = null;
        if (listM94712a != null) {
            List<ShoppingSearchCriteria.Boolean> list = listM94712a;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                BooleanValue c31977aM94717a = ((ShoppingSearchCriteria.Boolean) it.next()).getBooleanValue();
                listM123527n.add(new SDUIBooleanArg(c31977aM94717a.getId(), c31977aM94717a.getValue()));
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list2 = listM123527n;
        List<ShoppingSearchCriteria.Count> listM94713b = c31988f0.m94713b();
        if (listM94713b != null) {
            List<ShoppingSearchCriteria.Count> list3 = listM94713b;
            listM123527n2 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it4 = list3.iterator();
            while (it4.hasNext()) {
                NumberValue c32013yM94719a = ((ShoppingSearchCriteria.Count) it4.next()).getNumberValue();
                listM123527n2.add(new SDUIIntArg(c32013yM94719a.getId(), c32013yM94719a.getValue()));
            }
        } else {
            listM123527n2 = null;
        }
        if (listM123527n2 == null) {
            listM123527n2 = C41063f.m123527n();
        }
        List list4 = listM123527n2;
        List<ShoppingSearchCriteria.Date> listM94714c = c31988f0.m94714c();
        if (listM94714c != null) {
            List<ShoppingSearchCriteria.Date> list5 = listM94714c;
            listM123527n3 = new ArrayList(C41064g.m123540y(list5, 10));
            Iterator<T> it5 = list5.iterator();
            while (it5.hasNext()) {
                DateValue c31981cM94721a = ((ShoppingSearchCriteria.Date) it5.next()).getDateValue();
                listM123527n3.add(new SDUIDateArg(c31981cM94721a.getId(), toSDUIDate(c31981cM94721a.getValue().getDate())));
            }
        } else {
            listM123527n3 = null;
        }
        if (listM123527n3 == null) {
            listM123527n3 = C41063f.m123527n();
        }
        List list6 = listM123527n3;
        List<ShoppingSearchCriteria.Range> listM94715d = c31988f0.m94715d();
        if (listM94715d != null) {
            List<ShoppingSearchCriteria.Range> list7 = listM94715d;
            listM123527n4 = new ArrayList(C41064g.m123540y(list7, 10));
            Iterator<T> it6 = list7.iterator();
            while (it6.hasNext()) {
                RangeValue c34136t0M94723a = ((ShoppingSearchCriteria.Range) it6.next()).getRangeValue();
                listM123527n4.add(new SDUIRangeArg(c34136t0M94723a.getId(), new Range(c34136t0M94723a.m101695g(), c34136t0M94723a.m101694f())));
            }
        } else {
            listM123527n4 = null;
        }
        if (listM123527n4 == null) {
            listM123527n4 = C41063f.m123527n();
        }
        List list8 = listM123527n4;
        List<ShoppingSearchCriteria.Selection> listM94716e = c31988f0.m94716e();
        if (listM94716e != null) {
            List<ShoppingSearchCriteria.Selection> list9 = listM94716e;
            listM123527n5 = new ArrayList(C41064g.m123540y(list9, 10));
            Iterator<T> it7 = list9.iterator();
            while (it7.hasNext()) {
                SelectedValue c31984d0M94725a = ((ShoppingSearchCriteria.Selection) it7.next()).getSelectedValue();
                listM123527n5.add(new SDUIStringArg(c31984d0M94725a.getId(), c31984d0M94725a.getValue()));
            }
        }
        if (listM123527n5 == null) {
            listM123527n5 = C41063f.m123527n();
        }
        return new SDUIShoppingSearchCriteria(list2, list4, list6, list8, listM123527n5);
    }

    @NotNull
    public static final SDUITripsCardState toSDUITripsCardState(@NotNull kt3 kt3Var) {
        Intrinsics.checkNotNullParameter(kt3Var, "<this>");
        return WhenMappings.$EnumSwitchMapping$0[kt3Var.ordinal()] == 1 ? SDUITripsCardState.SELECTED : SDUITripsCardState.UNSELECTED;
    }

    @NotNull
    public static final SDUIViewWidth toSDUIViewWidth(@NotNull zs3 zs3Var) {
        Intrinsics.checkNotNullParameter(zs3Var, "<this>");
        return zs3Var == zs3.f207842h ? SDUIViewWidth.WRAP_CONTENT : SDUIViewWidth.MATCH_PARENT;
    }

    @NotNull
    public static final SDUIGraphic toSDUIGraphic(@NotNull PackagePriceLineText.Graphic cVar) {
        Mark markM140737c;
        Icon iconM140730a;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        UIGraphicFragment.OnIcon aVarM140726c = cVar.getUIGraphicFragment().getOnIcon();
        SDUIIcon sDUIIcon = (aVarM140726c == null || (iconM140730a = aVarM140726c.getIcon()) == null) ? null : toSDUIIcon(iconM140730a);
        UIGraphicFragment.OnMark cVarM140728e = cVar.getUIGraphicFragment().getOnMark();
        return new SDUIGraphic(sDUIIcon, (cVarM140728e == null || (markM140737c = cVarM140728e.getMark()) == null) ? null : toSDUIMark(markM140737c), null);
    }

    @NotNull
    public static final SDUIGraphic toSDUIGraphic(@NotNull TripsSlimCard.Graphic dVar) {
        Mark markM212252a;
        Icon iconM212247a;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        TripsSlimCard.OnIcon fVarM212241a = dVar.getOnIcon();
        SDUIIcon sDUIIcon = (fVarM212241a == null || (iconM212247a = fVarM212241a.getIcon()) == null) ? null : toSDUIIcon(iconM212247a);
        TripsSlimCard.OnMark hVarM212243c = dVar.getOnMark();
        SDUIMark sDUIMark = (hVarM212243c == null || (markM212252a = hVarM212243c.getMark()) == null) ? null : toSDUIMark(markM212252a);
        TripsSlimCard.OnIllustration gVarM212242b = dVar.getOnIllustration();
        return new SDUIGraphic(sDUIIcon, sDUIMark, gVarM212242b != null ? toSDUIIllustration(gVarM212242b) : null);
    }
}
