package com.expedia.productdetails.presentation;

import ah1.BatchingConfig;
import ah1.C0858a;
import ah1.EnumC0860c;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bk0.ViewInfo;
import bk0.ViewMetadata;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.androidcommon.performance.ScreenIdentifier;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.cars.utils.CarConstants;
import com.expedia.data.SelectedValue;
import com.expedia.data.ShoppingStore;
import com.expedia.data.UniversalDetailParams;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.UniversalSearchParamsKt;
import com.expedia.data.UniversalStateError;
import com.expedia.data.UniversalStateErrorKt;
import com.expedia.data.lodging.LodgingDetailParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.deeplink.UniversalDeepLinkParserKt;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.keyComponents.KeyComponentsProvider;
import com.expedia.keyComponents.ScreenData;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.performance.rum.utils.EvaluationDataExtensionsKt;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.productdetails.data.CompareOnboardingState;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.keyComponents.PageTrackingConstants;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventTypes;
import com.expedia.survey.ShoppingSurveyHandler;
import com.expedia.template.ShoppingComponentManager;
import com.expedia.template.ShoppingScreenTemplateState;
import com.expedia.template.ShoppingTemplateProvider;
import com.p063eg.android.core.template.models.TemplateState;
import du3.C23268a;
import ge2.C29725b;
import ge2.CompareOnboardingPayload;
import ig2.PropertyUnitCategorizationFeatureConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md0.DateInput;
import md0.DateRangeInput;
import md0.SponsoredContentContextInput;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import tj0.Error;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.ViewInit;
import tj0.ViewUnload;
import tj0.ViewUpdate;
import vj0.InterfaceC77835d;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import yg2.LodgingPropertyOffersConfig;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: ProductDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u0000à\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0099\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\b\b\u0001\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010(J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00106\u001a\u0004\u0018\u0001052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020&2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020&2\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020&2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u001d\u0010I\u001a\u0010\u0012\u0004\u0012\u00020G\u0012\u0006\u0012\u0004\u0018\u00010H0FH\u0002¢\u0006\u0004\bI\u0010JJ\u0019\u0010M\u001a\u00020&2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0004\bM\u0010NJ/\u0010U\u001a\u00020&2\u0006\u0010P\u001a\u00020O2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010Q2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020&H\u0002¢\u0006\u0004\bW\u0010(J\u000f\u0010X\u001a\u00020SH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020&H\u0002¢\u0006\u0004\bZ\u0010(J\u000f\u0010[\u001a\u00020SH\u0002¢\u0006\u0004\b[\u0010YJ\u000f\u0010\\\u001a\u00020&H\u0002¢\u0006\u0004\b\\\u0010(J!\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020G0]0QH\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020&H\u0002¢\u0006\u0004\b`\u0010(J\u000f\u0010a\u001a\u00020&H\u0002¢\u0006\u0004\ba\u0010(J\u0017\u0010d\u001a\u00020&2\u0006\u0010c\u001a\u00020bH\u0007¢\u0006\u0004\bd\u0010eJ\u001d\u0010j\u001a\u00020&2\u0006\u0010g\u001a\u00020f2\u0006\u0010i\u001a\u00020h¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020&¢\u0006\u0004\bl\u0010(J\u0015\u0010o\u001a\u00020&2\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bo\u0010pJ\r\u0010r\u001a\u00020q¢\u0006\u0004\br\u0010sJ\r\u0010u\u001a\u00020t¢\u0006\u0004\bu\u0010vJ\u0017\u0010x\u001a\u00020&2\b\u0010w\u001a\u0004\u0018\u00010G¢\u0006\u0004\bx\u0010yJ*\u0010\u007f\u001a\u00020&2\u0006\u0010{\u001a\u00020z2\u0012\u0010~\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020&0|¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020&H\u0014¢\u0006\u0005\b\u0081\u0001\u0010(J\u001e\u0010\u0082\u0001\u001a\u00020&2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010SH\u0007¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001JB\u0010\u0086\u0001\u001a\u00020&2\u0013\u0010\u0084\u0001\u001a\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020O0F2\u0019\u0010\u0085\u0001\u001a\u0014\u0012\u0004\u0012\u00020O\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0Q0FH\u0007¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001JV\u0010\u0086\u0001\u001a\u00020&2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010O2\u0010\b\u0002\u0010R\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010Q2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010K2\u000b\b\u0002\u0010\u0088\u0001\u001a\u0004\u0018\u00010S2\u000b\b\u0002\u0010\u0089\u0001\u001a\u0004\u0018\u00010SH\u0007¢\u0006\u0006\b\u0086\u0001\u0010\u008a\u0001J\u000f\u0010\u008b\u0001\u001a\u00020S¢\u0006\u0005\b\u008b\u0001\u0010YR\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u008c\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u008d\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u008e\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u008f\u0001R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\u000f\n\u0005\b\u0010\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\u000f\n\u0005\b\u0013\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001a\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u000f\n\u0005\b\u0015\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0099\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u009a\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u009b\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u009c\u0001R\u001d\u0010\u001f\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u001f\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010 \u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010¡\u0001R\u0019\u0010¢\u0001\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R.\u0010g\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u001e\n\u0005\bg\u0010¤\u0001\u0012\u0005\b©\u0001\u0010(\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R\u0017\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bi\u0010ª\u0001R\u0018\u0010¬\u0001\u001a\u00030«\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001e\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00020S0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R9\u0010¹\u0001\u001a\u0005\u0018\u00010±\u00012\n\u0010²\u0001\u001a\u0005\u0018\u00010±\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R\u0017\u0010º\u0001\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0018\u0010½\u0001\u001a\u00030¼\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001e\u0010¿\u0001\u001a\t\u0012\u0004\u0012\u00020b0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010°\u0001R#\u0010Á\u0001\u001a\t\u0012\u0004\u0012\u00020b0À\u00018\u0006¢\u0006\u0010\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R$\u0010Ç\u0001\u001a\n\u0012\u0005\u0012\u00030Æ\u00010Å\u00018\u0006¢\u0006\u0010\n\u0006\bÇ\u0001\u0010´\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R)\u0010Ë\u0001\u001a\u00020t2\u0007\u0010Ê\u0001\u001a\u00020t8\u0006@BX\u0086.¢\u0006\u000f\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0005\bÍ\u0001\u0010vR/\u0010Î\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010G0®\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÎ\u0001\u0010°\u0001\u0012\u0005\bÑ\u0001\u0010(\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u0019\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020G0Q8F¢\u0006\u0007\u001a\u0005\bÒ\u0001\u0010_R\u001b\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020S0À\u00018F¢\u0006\b\u001a\u0006\bÔ\u0001\u0010Ä\u0001¨\u0006Ö\u0001"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/ProductDetailsViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "flavourFeatureConfig", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "shoppingDeepLinkHandler", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/template/ShoppingTemplateProvider;", "Lcom/expedia/template/ShoppingScreenTemplateState$ProductDetailsTemplateState;", "shoppingTemplateProvider", "Lcom/expedia/template/ShoppingComponentManager;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "componentProvider", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/keyComponents/KeyComponentsProvider;", "productDetailKeyComponentProvider", "Lcom/expedia/survey/ShoppingSurveyHandler;", "shoppingSurveyHandler", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "localeProvider", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "lodgingPriceAlertsDataPersistence", "Lvj0/d;", "signalProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "propertyComparePersistence", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/template/ShoppingTemplateProvider;Lcom/expedia/template/ShoppingComponentManager;Ltj0/c0;Lcom/expedia/keyComponents/KeyComponentsProvider;Lcom/expedia/survey/ShoppingSurveyHandler;Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;Lvj0/d;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "", "updateInputParams", "()V", "initializeDetailState", "Lmd0/sl3;", "getSponsoredContentPartnerGalleryContextInput", "()Lmd0/sl3;", "Lyg2/d;", "getPropertyOffersConfig", "()Lyg2/d;", "Lig2/w6;", "getUnitCategorizationFeatureConfig", "()Lig2/w6;", "Lcom/expedia/bookings/androidcommon/data/lodging/PdpNTTIComponentListTypes;", "nttiComponentListTypes", "Lcom/expedia/keyComponents/ScreenData;", "provideScreenData", "(Lcom/expedia/bookings/androidcommon/data/lodging/PdpNTTIComponentListTypes;)Lcom/expedia/keyComponents/ScreenData;", "trackViewInit", "()Lkotlin/Unit;", "Lcom/eg/android/core/template/models/TemplateState$Loaded;", "templateState", "trackViewUpdate", "(Lcom/eg/android/core/template/models/TemplateState$Loaded;)V", "", "detailsError", "setDetailsError", "(Ljava/lang/Throwable;)V", "Lcom/expedia/data/UniversalSearchParams;", "searchParams", "updateSearchParameters", "(Lcom/expedia/data/UniversalSearchParams;)V", "", "", "", "getRemoteTemplateDataMapForEventLog", "()Ljava/util/Map;", "Lmd0/lc0;", "dates", "updateDatesParameters", "(Lmd0/lc0;)V", "", "adultCount", "", "childList", "", "isPetsSelected", "updateTravelersParameters", "(ILjava/util/List;Z)V", "viewUnload", "isLodgingSRPContainerActive", "()Z", "trackScreenStart", "isLodgingPDPChoreographyWithDataSharingEnabled", "triggerSurvey", "Lkotlin/Pair;", "createSurveyProperties", "()Ljava/util/List;", "loadComparePreferences", "publishCompareOnboardingSignal", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "state", "setStateForTesting", "(Lcom/expedia/productdetails/data/UniversalDetailsState;)V", "Lcom/expedia/data/ShoppingStore;", "shoppingStore", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "setUp", "(Lcom/expedia/data/ShoppingStore;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)V", "fetchProductTemplate", "Lokhttp3/HttpUrl;", "url", "extractAndStoreParamsFromUrl", "(Lokhttp3/HttpUrl;)V", "Lah1/a;", "getChoreographyManager", "()Lah1/a;", "Lbk0/d;", "provideViewMetaData", "()Lbk0/d;", "imageUrl", "setDetailsImage", "(Ljava/lang/String;)V", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "action", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "onShoppingNavAction", "onProductDetailsAction", "(Lcom/expedia/productdetails/presentation/ProductDetailsAction;Lkotlin/jvm/functions/Function1;)V", "onCleared", "setFilterParameters", "(Ljava/lang/Boolean;)V", "adultRoomsMap", "childrenRoomsMap", "setSearchParameters", "(Ljava/util/Map;Ljava/util/Map;)V", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "clearDates", "(Ljava/lang/Integer;Ljava/util/List;Lmd0/lc0;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "isLodgingPDPChoreographyEnabled", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/template/ShoppingTemplateProvider;", "getShoppingTemplateProvider", "()Lcom/expedia/template/ShoppingTemplateProvider;", "Lcom/expedia/template/ShoppingComponentManager;", "getComponentProvider", "()Lcom/expedia/template/ShoppingComponentManager;", "Ltj0/c0;", "getRumTrackerProvider", "()Ltj0/c0;", "Lcom/expedia/keyComponents/KeyComponentsProvider;", "Lcom/expedia/survey/ShoppingSurveyHandler;", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "getLodgingPriceAlertsDataPersistence$product_details_release", "()Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "Lvj0/d;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "hasTrackedScreenStartOrViewInit", "Z", "Lcom/expedia/data/ShoppingStore;", "getShoppingStore", "()Lcom/expedia/data/ShoppingStore;", "setShoppingStore", "(Lcom/expedia/data/ShoppingStore;)V", "getShoppingStore$annotations", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Law3/e0;", "_userLoginStateChanged", "Law3/e0;", "Lcom/eg/android/core/template/models/TemplateState;", "<set-?>", "productDetailsTemplate$delegate", "Ln0/i1;", "getProductDetailsTemplate", "()Lcom/eg/android/core/template/models/TemplateState;", "setProductDetailsTemplate", "(Lcom/eg/android/core/template/models/TemplateState;)V", "productDetailsTemplate", "choreographyManager", "Lah1/a;", "Lcom/expedia/productdetails/data/CompareOnboardingState;", "compareOnboardingState", "Lcom/expedia/productdetails/data/CompareOnboardingState;", "_detailsState", "Law3/s0;", "detailsState", "Law3/s0;", "getDetailsState", "()Law3/s0;", "Ln0/i1;", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "inputParams", "getInputParams", "()Ln0/i1;", "value", "viewMetadata", "Lbk0/d;", "getViewMetadata", "templateId", "getTemplateId", "()Law3/e0;", "getTemplateId$annotations", "getComponentsToTrack", "componentsToTrack", "getUserLoginStateChanged", "userLoginStateChanged", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductDetailsViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<UniversalDetailsState> _detailsState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _userLoginStateChanged;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final C0858a choreographyManager;

    @NotNull
    private final CompareOnboardingState compareOnboardingState;

    @NotNull
    private final ShoppingComponentManager<ProductDetailsComponent> componentProvider;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final InterfaceC5625s0<UniversalDetailsState> detailsState;

    @NotNull
    private final ProductFlavourFeatureConfig flavourFeatureConfig;
    private boolean hasTrackedScreenStartOrViewInit;

    @NotNull
    private final InterfaceC53449i1<UniversalDetailsInputState> inputParams;
    private LineOfBusiness lineOfBusiness;

    @NotNull
    private final LocaleProvider localeProvider;

    @NotNull
    private final LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final KeyComponentsProvider productDetailKeyComponentProvider;

    /* renamed from: productDetailsTemplate$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 productDetailsTemplate;

    @NotNull
    private final PersistenceProvider propertyComparePersistence;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final ShoppingDeepLinkHandler shoppingDeepLinkHandler;
    public ShoppingStore shoppingStore;

    @NotNull
    private final ShoppingSurveyHandler shoppingSurveyHandler;

    @NotNull
    private final ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState> shoppingTemplateProvider;

    @NotNull
    private final InterfaceC77835d signalProvider;

    @NotNull
    private final InterfaceC5597e0<String> templateId;

    @NotNull
    private final TnLEvaluator tnlEvaluator;
    private ViewMetadata viewMetadata;

    /* compiled from: ProductDetailsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/eg/android/core/template/models/TemplateState;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.productdetails.presentation.ProductDetailsViewModel$fetchProductTemplate$1", m123675f = "ProductDetailsViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.productdetails.presentation.ProductDetailsViewModel$fetchProductTemplate$1 */
    public static final class C172131 extends SuspendLambda implements Function2<TemplateState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C172131(Continuation<? super C172131> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C172131 c172131 = ProductDetailsViewModel.this.new C172131(continuation);
            c172131.L$0 = obj;
            return c172131;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(TemplateState templateState, Continuation<? super Unit> continuation) {
            return ((C172131) create(templateState, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            TemplateState templateState = (TemplateState) this.L$0;
            ProductDetailsViewModel.this.setProductDetailsTemplate(templateState);
            if (templateState instanceof TemplateState.Loaded) {
                ProductDetailsViewModel.this.trackViewUpdate((TemplateState.Loaded) templateState);
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductDetailsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lcom/eg/android/core/template/models/TemplateState;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.productdetails.presentation.ProductDetailsViewModel$fetchProductTemplate$2", m123675f = "ProductDetailsViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.productdetails.presentation.ProductDetailsViewModel$fetchProductTemplate$2 */
    public static final class C172142 extends SuspendLambda implements Function3<InterfaceC5606j<? super TemplateState>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        public C172142(Continuation<? super C172142> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super TemplateState> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return ProductDetailsViewModel.this.new C172142(continuation).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ProductDetailsViewModel.this.setProductDetailsTemplate(new TemplateState.Error(null, null, null, 0, null, 31, null));
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductDetailsViewModel(@NotNull IBaseUserStateManager userStateManager, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull TnLEvaluator tnlEvaluator, @NotNull ProductFlavourFeatureConfig flavourFeatureConfig, @NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState> shoppingTemplateProvider, @NotNull ShoppingComponentManager<ProductDetailsComponent> componentProvider, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull KeyComponentsProvider productDetailKeyComponentProvider, @NotNull ShoppingSurveyHandler shoppingSurveyHandler, @NotNull LocaleProvider localeProvider, @NotNull BrandNameSource brandNameSource, @NotNull LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence, @NotNull InterfaceC77835d signalProvider, @NotNull PersistenceProvider propertyComparePersistence) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(flavourFeatureConfig, "flavourFeatureConfig");
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "shoppingDeepLinkHandler");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(shoppingTemplateProvider, "shoppingTemplateProvider");
        Intrinsics.checkNotNullParameter(componentProvider, "componentProvider");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(productDetailKeyComponentProvider, "productDetailKeyComponentProvider");
        Intrinsics.checkNotNullParameter(shoppingSurveyHandler, "shoppingSurveyHandler");
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(lodgingPriceAlertsDataPersistence, "lodgingPriceAlertsDataPersistence");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(propertyComparePersistence, "propertyComparePersistence");
        this.tnlEvaluator = tnlEvaluator;
        this.flavourFeatureConfig = flavourFeatureConfig;
        this.shoppingDeepLinkHandler = shoppingDeepLinkHandler;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.shoppingTemplateProvider = shoppingTemplateProvider;
        this.componentProvider = componentProvider;
        this.rumTrackerProvider = rumTrackerProvider;
        this.productDetailKeyComponentProvider = productDetailKeyComponentProvider;
        this.shoppingSurveyHandler = shoppingSurveyHandler;
        this.localeProvider = localeProvider;
        this.brandNameSource = brandNameSource;
        this.lodgingPriceAlertsDataPersistence = lodgingPriceAlertsDataPersistence;
        this.signalProvider = signalProvider;
        this.propertyComparePersistence = propertyComparePersistence;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this._userLoginStateChanged = C5629u0.m25784a(Boolean.valueOf(userStateManager.isUserAuthenticated()));
        this.productDetailsTemplate = C53513x2.m167685f(null, null, 2, null);
        this.choreographyManager = new C0858a(C4089e1.m18680a(this));
        boolean z14 = false;
        int i14 = 3;
        this.compareOnboardingState = new CompareOnboardingState(z14, z14, i14, null);
        InterfaceC5597e0<UniversalDetailsState> interfaceC5597e0M25784a = C5629u0.m25784a(new UniversalDetailsState(null, null, null, null, null, null, false, false, null, null, false, null, null, 8191, null));
        this._detailsState = interfaceC5597e0M25784a;
        this.detailsState = C5608k.m25678b(interfaceC5597e0M25784a);
        List list = null;
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        this.inputParams = C53513x2.m167685f(new UniversalDetailsInputState(new UniversalDetailParams(0 == true ? 1 : 0, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0), new UniversalSearchParams(null, list, null, null, 0, null, false, 0 == true ? 1 : 0, SuggestionResultType.REGION, null), new UniversalFilterParams(list, objArr2, objArr3, null, 15, objArr)), null, 2, null);
        this.templateId = C5629u0.m25784a(null);
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().distinct().filter(new InterfaceC88527q() { // from class: com.expedia.productdetails.presentation.ProductDetailsViewModel.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.productdetails.presentation.ProductDetailsViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean state) {
                Intrinsics.checkNotNullParameter(state, "state");
                ProductDetailsViewModel.this._userLoginStateChanged.setValue(state);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    private final List<Pair<String, String>> createSurveyProperties() {
        Pair pairM122991a = TuplesKt.m122991a(QualtricsProperty.VIEW.getKey(), Constants.LODGING_PDP_VIEW);
        String key = QualtricsProperty.SURVEY.getKey();
        String brandName = this.brandNameSource.getBrandName();
        Locale locale = Locale.ROOT;
        String lowerCase = brandName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Pair pairM122991a2 = TuplesKt.m122991a(key, C41405k.m130407J(Constants.LODGING_PDP_SURVEY, "{brand}", lowerCase, false, 4, null));
        Pair pairM122991a3 = TuplesKt.m122991a(QualtricsProperty.LOCALE.getKey(), this.localeProvider.getLocale().getLanguage() + "_" + this.localeProvider.getLocale().getCountry());
        Pair pairM122991a4 = TuplesKt.m122991a(QualtricsProperty.LOB.getKey(), Constants.LODGING_LOB_SURVEY);
        String key2 = QualtricsProperty.APP.getKey();
        String lowerCase2 = this.brandNameSource.getBrandName().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return C41063f.m123530q(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, TuplesKt.m122991a(key2, lowerCase2));
    }

    private final LodgingPropertyOffersConfig getPropertyOffersConfig() {
        return new LodgingPropertyOffersConfig(false, true, !this.flavourFeatureConfig.isVrBrand(), 1, null);
    }

    private final Map<String, Object> getRemoteTemplateDataMapForEventLog() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (getProductDetailsTemplate() instanceof TemplateState.Loaded) {
            TemplateState productDetailsTemplate = getProductDetailsTemplate();
            Intrinsics.m123813h(productDetailsTemplate, "null cannot be cast to non-null type com.eg.android.core.template.models.TemplateState.Loaded");
            linkedHashMap.put(RumPerformanceTrackerConstants.TEMPLATE_ID, ((TemplateState.Loaded) productDetailsTemplate).getResponse().getId());
        }
        linkedHashMap.put(ProductTemplateFailureEventKeys.SEARCH_PARAM, UniversalDetailsInputStateKt.getProductIdentifierInput(this.inputParams.getValue()).toString());
        linkedHashMap.put(ProductTemplateFailureEventKeys.FAILURE_TYPE, ProductTemplateFailureEventTypes.COMPONENT_PARSING_FAILURE);
        linkedHashMap.put(ProductTemplateFailureEventKeys.EVENT_TYPE, ProductTemplateFailureEventTypes.PRODUCT_REMOTE_TEMPLATE_FAILURE);
        return linkedHashMap;
    }

    private final SponsoredContentContextInput getSponsoredContentPartnerGalleryContextInput() {
        return new SponsoredContentContextInput(HotelDetailConstants.PDP_PAGE_IDENTITY_PAGE_IDENTIFIER_VALUE, Constants.PARTNER_GALLERY_SPONSORED_CONTENT_ID, null, null, 12, null);
    }

    private final PropertyUnitCategorizationFeatureConfig getUnitCategorizationFeatureConfig() {
        return new PropertyUnitCategorizationFeatureConfig(false, TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.GroundTransportationLodgingFeatureGate, false, 2, null), false, true, true, null, TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null), true, 32, null);
    }

    private final void initializeDetailState() {
        InterfaceC5597e0<UniversalDetailsState> interfaceC5597e0 = this._detailsState;
        interfaceC5597e0.setValue(UniversalDetailsState.copy$default(interfaceC5597e0.getValue(), null, null, null, getUnitCategorizationFeatureConfig(), getPropertyOffersConfig(), getSponsoredContentPartnerGalleryContextInput(), false, false, null, null, false, null, null, 8135, null));
    }

    private final boolean isLodgingPDPChoreographyWithDataSharingEnabled() {
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        return Intrinsics.m123810e(lineOfBusiness.name(), "HOTELS") && TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnlEvaluator, TnLMVTValue.APP_SHELL_LODGING_PDP_CHOREOGRAPHY, false, 2, null);
    }

    private final boolean isLodgingSRPContainerActive() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.LODGING_SRP_CONTAINER_FEATURE_GATE, false, 2, null) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.LODGING_SRP_CONTAINER_TNL, false, 2, null);
    }

    private final void loadComparePreferences() {
        this.compareOnboardingState.setCompareOnboardingDisabled(this.propertyComparePersistence.getBoolean("lodgingCompareOnboardingDisabled", false));
        this.compareOnboardingState.setComparePeekEnabled(this.propertyComparePersistence.getBoolean("peekEnabled", true));
    }

    private final ScreenData provideScreenData(PdpNTTIComponentListTypes nttiComponentListTypes) {
        KeyComponentsProvider keyComponentsProvider = this.productDetailKeyComponentProvider;
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        return keyComponentsProvider.provideKeyComponents(lineOfBusiness, nttiComponentListTypes);
    }

    private final void publishCompareOnboardingSignal() {
        if (!this.compareOnboardingState.getCompareOnboardingDisabled() || this.compareOnboardingState.getComparePeekEnabled()) {
            this.signalProvider.publish(new C29725b(new CompareOnboardingPayload(!this.compareOnboardingState.getCompareOnboardingDisabled(), this.compareOnboardingState.getComparePeekEnabled())));
            this.compareOnboardingState.setCompareOnboardingDisabled(true);
            this.compareOnboardingState.setComparePeekEnabled(false);
        }
    }

    private final void setDetailsError(Throwable detailsError) {
        UniversalStateError stateError = detailsError != null ? UniversalStateErrorKt.toStateError(detailsError) : null;
        InterfaceC5597e0<UniversalDetailsState> interfaceC5597e0 = this._detailsState;
        interfaceC5597e0.setValue(UniversalDetailsState.copy$default(interfaceC5597e0.getValue(), stateError, null, null, null, null, null, false, detailsError == null, null, null, false, null, null, 8062, null));
    }

    public static /* synthetic */ void setFilterParameters$default(ProductDetailsViewModel productDetailsViewModel, Boolean bool, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = null;
        }
        productDetailsViewModel.setFilterParameters(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProductDetailsTemplate(TemplateState templateState) {
        this.productDetailsTemplate.setValue(templateState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setSearchParameters$default(ProductDetailsViewModel productDetailsViewModel, Integer num, List list, DateRangeInput lc0Var, Boolean bool, Boolean bool2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = null;
        }
        if ((i14 & 2) != 0) {
            list = null;
        }
        if ((i14 & 4) != 0) {
            lc0Var = null;
        }
        if ((i14 & 8) != 0) {
            bool = null;
        }
        if ((i14 & 16) != 0) {
            bool2 = null;
        }
        productDetailsViewModel.setSearchParameters(num, list, lc0Var, bool, bool2);
    }

    private final void trackScreenStart() {
        ScreenData screenDataProvideScreenData = provideScreenData(PdpNTTIComponentListTypes.NTTI_LEGACY);
        if (screenDataProvideScreenData != null) {
            this.rumTrackerProvider.trackEvent(new ViewInit(screenDataProvideScreenData.getScreenId().getId(), screenDataProvideScreenData.getScreenId().getId(), screenDataProvideScreenData.getKeyComponentIds(), null, 8, null));
        }
    }

    private final Unit trackViewInit() {
        ScreenData screenDataProvideScreenData = provideScreenData(PdpNTTIComponentListTypes.NTTI_WITH_CONTENT);
        if (screenDataProvideScreenData == null) {
            return null;
        }
        Pair<String, String> performanceTrackerEgtnlAttributePair = EvaluationDataExtensionsKt.toPerformanceTrackerEgtnlAttributePair(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnlEvaluator, TnLMVTValue.APP_SHELL_LODGING_PDP_CHOREOGRAPHY, false, 2, null));
        this.rumTrackerProvider.trackEvent(new ViewInit(provideViewMetaData().getViewID(), provideViewMetaData().getViewInfo().getPageName(), screenDataProvideScreenData.getKeyComponentIds(), C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293465e, C41076s.m123584f(TuplesKt.m122991a(performanceTrackerEgtnlAttributePair.m122967a(), performanceTrackerEgtnlAttributePair.m122968b()))))));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackViewUpdate(TemplateState.Loaded templateState) {
        ViewMetadata c6673dProvideViewMetaData = provideViewMetaData();
        Map mapM123584f = C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, C41076s.m123584f(TuplesKt.m122991a(RumPerformanceTrackerConstants.TEMPLATE_ID, templateState.getResponse().getId()))));
        ScreenData screenDataProvideScreenData = provideScreenData(PdpNTTIComponentListTypes.NTTI_WITH_CONTENT);
        ScreenData screenDataProvideScreenData2 = provideScreenData(PdpNTTIComponentListTypes.NTTI_LEGACY);
        if (screenDataProvideScreenData2 != null) {
            this.rumTrackerProvider.trackEvent(new ViewUpdate(screenDataProvideScreenData2.getScreenId().getId(), screenDataProvideScreenData2.getKeyComponentIds(), mapM123584f));
        }
        if (screenDataProvideScreenData != null) {
            this.rumTrackerProvider.trackEvent(new ViewUpdate(c6673dProvideViewMetaData.getViewID(), screenDataProvideScreenData.getKeyComponentIds(), mapM123584f));
        }
    }

    private final void triggerSurvey() {
        ShoppingSurveyHandler.DefaultImpls.triggerSurvey$default(this.shoppingSurveyHandler, this.flavourFeatureConfig.getSurveyIdForPropertyDetail(), this.flavourFeatureConfig.getSurveyInterceptIdForPropertyDetail(), createSurveyProperties(), null, 8, null);
    }

    private final void updateDatesParameters(DateRangeInput dates) {
        if (dates == null) {
            setSearchParameters$default(this, null, null, null, null, Boolean.TRUE, 15, null);
        } else {
            setSearchParameters$default(this, null, null, dates, null, null, 27, null);
        }
        updateInputParams();
    }

    private final void updateInputParams() {
        UniversalDetailsInputState universalDetailsInputState = new UniversalDetailsInputState(getShoppingStore().getUniversalDetailParams(), getShoppingStore().get_universalSearchParams(), getShoppingStore().get_universalSearchParams().getFilterParams());
        if (Intrinsics.m123810e(this.inputParams.getValue(), universalDetailsInputState)) {
            return;
        }
        this.inputParams.setValue(universalDetailsInputState);
    }

    private final void updateSearchParameters(UniversalSearchParams searchParams) {
        if (Intrinsics.m123810e(getShoppingStore().get_universalSearchParams(), searchParams)) {
            return;
        }
        getShoppingStore().updateSearchParams(searchParams);
    }

    private final void updateTravelersParameters(int adultCount, List<Integer> childList, boolean isPetsSelected) {
        setSearchParameters$default(this, Integer.valueOf(adultCount), childList, null, null, null, 28, null);
        setFilterParameters(Boolean.valueOf(isPetsSelected));
        updateInputParams();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void viewUnload() {
        ScreenData screenDataProvideScreenData = provideScreenData(PdpNTTIComponentListTypes.NTTI_LEGACY);
        int i14 = 2;
        Map map = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (screenDataProvideScreenData != null) {
            this.rumTrackerProvider.trackEvent(new ViewUnload(screenDataProvideScreenData.getScreenId().getId(), map, i14, objArr3 == true ? 1 : 0));
        }
        this.rumTrackerProvider.trackEvent(new ViewUnload(provideViewMetaData().getViewID(), objArr2 == true ? 1 : 0, i14, objArr == true ? 1 : 0));
    }

    public final void extractAndStoreParamsFromUrl(@NotNull HttpUrl url) {
        LodgingSearchParams lodgingSearchParams;
        Intrinsics.checkNotNullParameter(url, "url");
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        UniversalDetailParams detailParams = UniversalDeepLinkParserKt.parseDetailParams(url, lineOfBusiness, this.shoppingDeepLinkHandler);
        if (detailParams != null) {
            getShoppingStore().setUniversalDetailParams(detailParams);
            LodgingDetailParams lodgingDetailParams = detailParams instanceof LodgingDetailParams ? (LodgingDetailParams) detailParams : null;
            if (lodgingDetailParams != null && (lodgingSearchParams = lodgingDetailParams.getLodgingSearchParams()) != null) {
                getShoppingStore().updateSearchParams(lodgingSearchParams);
            }
            updateInputParams();
        }
        String strQueryParameter = url.queryParameter("turnoffalerts");
        if (strQueryParameter == null || !Boolean.parseBoolean(strQueryParameter)) {
            return;
        }
        InterfaceC5597e0<UniversalDetailsState> interfaceC5597e0 = this._detailsState;
        interfaceC5597e0.setValue(UniversalDetailsState.copy$default(interfaceC5597e0.getValue(), null, null, null, null, null, null, false, false, null, null, true, null, null, 7167, null));
    }

    public final void fetchProductTemplate() {
        InterfaceC5604i<TemplateState> offlineTemplateState;
        if (com.expedia.bookings.tnl.EvaluationDataExtensionsKt.isVariant(this.tnlEvaluator.evaluate(TnLMVTValue.LODGING_PDP_CONTAINER_REMOTE_TEMPLATE.getExperimentId()))) {
            ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState> shoppingTemplateProvider = this.shoppingTemplateProvider;
            LineOfBusiness lineOfBusiness = this.lineOfBusiness;
            if (lineOfBusiness == null) {
                Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
                lineOfBusiness = null;
            }
            offlineTemplateState = shoppingTemplateProvider.fetchPageLayoutDetails(lineOfBusiness, UniversalDetailsInputStateKt.getProductIdentifierInput(this.inputParams.getValue()));
        } else if (this.tnlEvaluator.isVariant(TnLMVTValue.NATIVE_LOCAL_TEMPLATING, true)) {
            ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState> shoppingTemplateProvider2 = this.shoppingTemplateProvider;
            LineOfBusiness lineOfBusiness2 = this.lineOfBusiness;
            if (lineOfBusiness2 == null) {
                Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
                lineOfBusiness2 = null;
            }
            offlineTemplateState = shoppingTemplateProvider2.getOfflineTemplateState(lineOfBusiness2, UniversalDetailsInputStateKt.getProductIdentifierInput(this.inputParams.getValue()), this.templateId.getValue());
        } else {
            ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState> shoppingTemplateProvider3 = this.shoppingTemplateProvider;
            LineOfBusiness lineOfBusiness3 = this.lineOfBusiness;
            if (lineOfBusiness3 == null) {
                Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
                lineOfBusiness3 = null;
            }
            offlineTemplateState = shoppingTemplateProvider3.getOfflineTemplateState(lineOfBusiness3, UniversalDetailsInputStateKt.getProductIdentifierInput(this.inputParams.getValue()), "");
        }
        C5608k.m25664O(C5608k.m25688g(C5608k.m25669T(offlineTemplateState, new C172131(null)), new C172142(null)), C4089e1.m18680a(this));
    }

    @NotNull
    public final C0858a getChoreographyManager() {
        C0858a c0858a = this.choreographyManager;
        c0858a.m2714l(new BatchingConfig(10, EnumC0860c.f4215d));
        return c0858a;
    }

    @NotNull
    public final ShoppingComponentManager<ProductDetailsComponent> getComponentProvider() {
        return this.componentProvider;
    }

    @NotNull
    public final List<String> getComponentsToTrack() {
        return C41063f.m123530q(ProductDetailsComponentIdKt.PRODUCT_DETAILS_NAVIGATION_BAR, ProductDetailsComponentId.UNIT_CATEGORIZATION.getIdentifier(), ProductDetailsComponentId.PRODUCT_DETAILS_CAROUSEL.getIdentifier(), ProductDetailsComponentId.PRODUCT_CONTENT.getIdentifier(), ProductDetailsComponentId.PRICE_SUMMARY.getIdentifier(), ProductDetailsComponentId.PRODUCT_DATES_TRAVELER_SELECTOR.getIdentifier());
    }

    @NotNull
    public final InterfaceC5625s0<UniversalDetailsState> getDetailsState() {
        return this.detailsState;
    }

    @NotNull
    public final InterfaceC53449i1<UniversalDetailsInputState> getInputParams() {
        return this.inputParams;
    }

    @NotNull
    /* renamed from: getLodgingPriceAlertsDataPersistence$product_details_release, reason: from getter */
    public final LodgingPriceAlertsDataPersistence getLodgingPriceAlertsDataPersistence() {
        return this.lodgingPriceAlertsDataPersistence;
    }

    public final TemplateState getProductDetailsTemplate() {
        return (TemplateState) this.productDetailsTemplate.getValue();
    }

    @NotNull
    public final InterfaceC72640c0 getRumTrackerProvider() {
        return this.rumTrackerProvider;
    }

    @NotNull
    public final ShoppingStore getShoppingStore() {
        ShoppingStore shoppingStore = this.shoppingStore;
        if (shoppingStore != null) {
            return shoppingStore;
        }
        Intrinsics.m123828w("shoppingStore");
        return null;
    }

    @NotNull
    public final ShoppingTemplateProvider<ShoppingScreenTemplateState.ProductDetailsTemplateState> getShoppingTemplateProvider() {
        return this.shoppingTemplateProvider;
    }

    @NotNull
    public final InterfaceC5597e0<String> getTemplateId() {
        return this.templateId;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getUserLoginStateChanged() {
        return this._userLoginStateChanged;
    }

    @NotNull
    public final ViewMetadata getViewMetadata() {
        ViewMetadata c6673d = this.viewMetadata;
        if (c6673d != null) {
            return c6673d;
        }
        Intrinsics.m123828w("viewMetadata");
        return null;
    }

    public final boolean isLodgingPDPChoreographyEnabled() {
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        return Intrinsics.m123810e(lineOfBusiness.name(), "HOTELS") && this.tnlEvaluator.isVariant(TnLMVTValue.APP_SHELL_LODGING_PDP_CHOREOGRAPHY, true);
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        this.compositeDisposable.m264282e();
        super.onCleared();
        this.hasTrackedScreenStartOrViewInit = false;
        viewUnload();
    }

    public final void onProductDetailsAction(@NotNull ProductDetailsAction action, @NotNull Function1<? super ShoppingNavAction, Unit> onShoppingNavAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onShoppingNavAction, "onShoppingNavAction");
        if (action instanceof ProductDetailsAction.FireMesoBeacon) {
            this.mesoEventCollectorDataSource.fireBeacon(((ProductDetailsAction.FireMesoBeacon) action).getUrl());
            return;
        }
        if (action instanceof ProductDetailsAction.NavigateBack) {
            if (!isLodgingSRPContainerActive()) {
                ProductDetailsAction.NavigateBack navigateBack = (ProductDetailsAction.NavigateBack) action;
                if (navigateBack.getLodgingSearchParams() != null) {
                    onShoppingNavAction.invoke(new ShoppingNavAction.NavigateBackToLegacySRP(navigateBack.getLodgingSearchParams(), navigateBack.getUniversalFilterParams()));
                    publishCompareOnboardingSignal();
                    return;
                }
            }
            onShoppingNavAction.invoke(ShoppingNavAction.NavigateBack.INSTANCE);
            return;
        }
        if (action instanceof ProductDetailsAction.ReloadTemplate) {
            fetchProductTemplate();
            return;
        }
        if (action instanceof ProductDetailsAction.UpdateSearchParameters) {
            updateSearchParameters(((ProductDetailsAction.UpdateSearchParameters) action).getParams());
            onShoppingNavAction.invoke(ShoppingNavAction.NavigateBack.INSTANCE);
            return;
        }
        if (action instanceof ProductDetailsAction.LoyaltyPointsSwitchChanged) {
            setSearchParameters$default(this, null, null, null, Boolean.valueOf(((ProductDetailsAction.LoyaltyPointsSwitchChanged) action).getShopWithPoints()), null, 23, null);
            updateInputParams();
            return;
        }
        if (action instanceof ProductDetailsAction.NavigateToLink) {
            onShoppingNavAction.invoke(new ShoppingNavAction.NavigateToLink(((ProductDetailsAction.NavigateToLink) action).getUrl()));
            return;
        }
        if (action instanceof ProductDetailsAction.ErrorEvent) {
            if (this._detailsState.getValue().getProductDetailsError() == null) {
                setDetailsError(((ProductDetailsAction.ErrorEvent) action).getThrowable());
                return;
            }
            return;
        }
        if (action instanceof ProductDetailsAction.RetryQueries) {
            setDetailsError(null);
            this.choreographyManager.m2710h();
            return;
        }
        if (action instanceof ProductDetailsAction.NavigateToSignInSignUp) {
            onShoppingNavAction.invoke(new ShoppingNavAction.NavigateToSignInSignUp(((ProductDetailsAction.NavigateToSignInSignUp) action).getUri()));
            return;
        }
        if (action instanceof ProductDetailsAction.UpdateLastVisibleComponentIdForScroll) {
            InterfaceC5597e0<UniversalDetailsState> interfaceC5597e0 = this._detailsState;
            interfaceC5597e0.setValue(UniversalDetailsState.copy$default(interfaceC5597e0.getValue(), null, null, null, null, null, null, false, false, null, null, false, ((ProductDetailsAction.UpdateLastVisibleComponentIdForScroll) action).getLastVisibleComponentId(), null, 6143, null));
            return;
        }
        if (action instanceof ProductDetailsAction.UpdateTravelers) {
            ProductDetailsAction.UpdateTravelers updateTravelers = (ProductDetailsAction.UpdateTravelers) action;
            updateTravelersParameters(updateTravelers.getAdults(), updateTravelers.getChildren(), updateTravelers.getPets());
            return;
        }
        if (action instanceof ProductDetailsAction.UpdateTravelersMap) {
            ProductDetailsAction.UpdateTravelersMap updateTravelersMap = (ProductDetailsAction.UpdateTravelersMap) action;
            setSearchParameters(updateTravelersMap.getAdultsMap(), updateTravelersMap.getChildrenMap());
            updateInputParams();
            return;
        }
        if (action instanceof ProductDetailsAction.UpdateDates) {
            updateDatesParameters(((ProductDetailsAction.UpdateDates) action).getDates());
            return;
        }
        if (action instanceof ProductDetailsAction.NavigateToCheckout) {
            onShoppingNavAction.invoke(new ShoppingNavAction.NavigateToCheckout(((ProductDetailsAction.NavigateToCheckout) action).getData()));
            return;
        }
        if (action instanceof ProductDetailsAction.UpdatePrepareCheckoutLoadingState) {
            this._detailsState.setValue(UniversalDetailsState.copy$default(this.detailsState.getValue(), null, null, null, null, null, null, false, false, ((ProductDetailsAction.UpdatePrepareCheckoutLoadingState) action).isLoading() ? UniversalDetailsState.PrepareCheckoutInteractionState.Loading.INSTANCE : null, null, false, null, null, 7935, null));
            return;
        }
        if (action instanceof ProductDetailsAction.UpdatePrepareCheckoutErrorState) {
            this._detailsState.setValue(UniversalDetailsState.copy$default(this.detailsState.getValue(), null, null, null, null, null, null, false, false, null, ((ProductDetailsAction.UpdatePrepareCheckoutErrorState) action).getState(), false, null, null, 7679, null));
            return;
        }
        if (action instanceof ProductDetailsAction.ShowLoading) {
            InterfaceC5597e0<UniversalDetailsState> interfaceC5597e02 = this._detailsState;
            interfaceC5597e02.setValue(UniversalDetailsState.copy$default(interfaceC5597e02.getValue(), null, null, null, null, null, null, ((ProductDetailsAction.ShowLoading) action).isLoading(), false, null, null, false, null, null, 8127, null));
            return;
        }
        if (action instanceof ProductDetailsAction.ShowComponentsLoading) {
            InterfaceC5597e0<UniversalDetailsState> interfaceC5597e03 = this._detailsState;
            interfaceC5597e03.setValue(UniversalDetailsState.copy$default(interfaceC5597e03.getValue(), null, null, null, null, null, null, false, ((ProductDetailsAction.ShowComponentsLoading) action).isLoading(), null, null, false, null, null, 8063, null));
            return;
        }
        if (action instanceof ProductDetailsAction.ShowSurvey) {
            triggerSurvey();
            return;
        }
        if (action instanceof ProductDetailsAction.NavigateToProductDetails) {
            ProductDetailsAction.NavigateToProductDetails navigateToProductDetails = (ProductDetailsAction.NavigateToProductDetails) action;
            onShoppingNavAction.invoke(new ShoppingNavAction.NavigateToProductDetailsFromPDP(navigateToProductDetails.getUrl(), navigateToProductDetails.getImageUrl()));
            return;
        }
        if (action instanceof ProductDetailsAction.UpdateToolbarTitle) {
            InterfaceC5597e0<UniversalDetailsState> interfaceC5597e04 = this._detailsState;
            interfaceC5597e04.setValue(UniversalDetailsState.copy$default(interfaceC5597e04.getValue(), null, null, ((ProductDetailsAction.UpdateToolbarTitle) action).getTitle(), null, null, null, false, false, null, null, false, null, null, 8187, null));
        } else if (action instanceof ProductDetailsAction.UpdateInfoDialogState) {
            InterfaceC5597e0<UniversalDetailsState> interfaceC5597e05 = this._detailsState;
            interfaceC5597e05.setValue(UniversalDetailsState.copy$default(interfaceC5597e05.getValue(), null, null, null, null, null, null, false, false, null, null, false, null, ((ProductDetailsAction.UpdateInfoDialogState) action).getState(), 4095, null));
        } else if ((action instanceof ProductDetailsAction.LogEventsToDatadog) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.LODGING_PDP_CONTAINER_REMOTE_TEMPLATE_SPLUNK_LOGGING, false, 2, null)) {
            ProductDetailsAction.LogEventsToDatadog logEventsToDatadog = (ProductDetailsAction.LogEventsToDatadog) action;
            this.rumTrackerProvider.trackEvent(new Error(ScreenId.UNIVERSAL_LODGING_PDP.getId(), C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, C41077t.m123597q(logEventsToDatadog.getData(), getRemoteTemplateDataMapForEventLog()))), logEventsToDatadog.getMessage(), logEventsToDatadog.getRumErrorSource(), logEventsToDatadog.getError()));
        }
    }

    @NotNull
    public final ViewMetadata provideViewMetaData() {
        ScreenIdentifier screenId;
        if (this.viewMetadata == null) {
            PageTrackingConstants pageTrackingConstants = PageTrackingConstants.INSTANCE;
            ScreenData screenDataProvideScreenData = provideScreenData(PdpNTTIComponentListTypes.NTTI_WITH_CONTENT);
            LineOfBusiness lineOfBusiness = null;
            String pageName = pageTrackingConstants.toPageName((screenDataProvideScreenData == null || (screenId = screenDataProvideScreenData.getScreenId()) == null) ? null : screenId.getId());
            LineOfBusiness lineOfBusiness2 = this.lineOfBusiness;
            if (lineOfBusiness2 == null) {
                Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            } else {
                lineOfBusiness = lineOfBusiness2;
            }
            this.viewMetadata = new ViewMetadata(new ViewInfo(pageName, pageTrackingConstants.toPageIdentifier(lineOfBusiness), C41063f.m123527n()), null, null, null, 14, null);
        }
        return getViewMetadata();
    }

    public final void setDetailsImage(String imageUrl) {
        if (!isLodgingPDPChoreographyWithDataSharingEnabled() || imageUrl == null || imageUrl.length() <= 0) {
            return;
        }
        InterfaceC5597e0<UniversalDetailsState> interfaceC5597e0 = this._detailsState;
        interfaceC5597e0.setValue(UniversalDetailsState.copy$default(interfaceC5597e0.getValue(), null, imageUrl, null, null, null, null, false, false, null, null, false, null, null, 8189, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.util.List] */
    public final void setFilterParameters(Boolean isPetsSelected) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = getShoppingStore().get_universalSearchParams().getFilterParams().getSelections();
        if (isPetsSelected != null) {
            SelectedValue selectedValue = new SelectedValue("house_rules_group", "pets_allowed");
            Iterable iterable = (Iterable) objectRef.f160328d;
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!Intrinsics.m123810e(((SelectedValue) obj).getId(), selectedValue.getId())) {
                    arrayList.add(obj);
                }
            }
            T tW0 = arrayList;
            if (isPetsSelected.booleanValue()) {
                tW0 = CollectionsKt.m123320W0(arrayList, selectedValue);
            }
            objectRef.f160328d = tW0;
            SelectedValue selectedValue2 = new SelectedValue(Constants.HOTEL_FILTER_AMENITIES_KEY, "PETS");
            Iterable iterable2 = (Iterable) objectRef.f160328d;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : iterable2) {
                if (!Intrinsics.m123810e(((SelectedValue) obj2).getId(), selectedValue2.getId())) {
                    arrayList2.add(obj2);
                }
            }
            T tW02 = arrayList2;
            if (isPetsSelected.booleanValue()) {
                tW02 = CollectionsKt.m123320W0(arrayList2, selectedValue2);
            }
            objectRef.f160328d = tW02;
        }
        UniversalFilterParams universalFilterParamsCopy$default = UniversalFilterParams.copy$default(getShoppingStore().get_universalSearchParams().getFilterParams(), null, null, null, (List) objectRef.f160328d, 7, null);
        UniversalSearchParams universalSearchParams = getShoppingStore().get_universalSearchParams();
        LodgingSearchParams lodgingSearchParams = universalSearchParams instanceof LodgingSearchParams ? (LodgingSearchParams) universalSearchParams : null;
        if (lodgingSearchParams != null) {
            getShoppingStore().updateSearchParams(LodgingSearchParams.copy$default(lodgingSearchParams, null, null, null, null, 0, null, false, universalFilterParamsCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388479, null));
        }
    }

    public final void setSearchParameters(@NotNull Map<Integer, Integer> adultRoomsMap, @NotNull Map<Integer, ? extends List<Integer>> childrenRoomsMap) {
        LodgingSearchParams lodgingSearchParams;
        Intrinsics.checkNotNullParameter(adultRoomsMap, "adultRoomsMap");
        Intrinsics.checkNotNullParameter(childrenRoomsMap, "childrenRoomsMap");
        UniversalDetailParams universalDetailParams = getShoppingStore().getUniversalDetailParams();
        LodgingDetailParams lodgingDetailParams = universalDetailParams instanceof LodgingDetailParams ? (LodgingDetailParams) universalDetailParams : null;
        if (lodgingDetailParams == null || (lodgingSearchParams = lodgingDetailParams.getLodgingSearchParams()) == null) {
            return;
        }
        LodgingDetailParams lodgingDetailParamsCopy$default = LodgingDetailParams.copy$default(lodgingDetailParams, null, null, null, LodgingSearchParams.copy$default(lodgingSearchParams, null, null, null, null, 0, null, false, null, adultRoomsMap, childrenRoomsMap, null, null, null, null, null, null, null, null, null, null, null, null, null, 8387839, null), null, 23, null);
        getShoppingStore().setUniversalDetailParams(lodgingDetailParamsCopy$default);
        LodgingSearchParams lodgingSearchParams2 = lodgingDetailParamsCopy$default.getLodgingSearchParams();
        if (lodgingSearchParams2 != null) {
            getShoppingStore().updateSearchParams(lodgingSearchParams2);
        }
    }

    public final void setShoppingStore(@NotNull ShoppingStore shoppingStore) {
        Intrinsics.checkNotNullParameter(shoppingStore, "<set-?>");
        this.shoppingStore = shoppingStore;
    }

    public final void setStateForTesting(@NotNull UniversalDetailsState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._detailsState.setValue(state);
    }

    public final void setUp(@NotNull ShoppingStore shoppingStore, @NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(shoppingStore, "shoppingStore");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        this.lineOfBusiness = lineOfBusiness;
        setShoppingStore(shoppingStore);
        getShoppingStore().registerOnSaveInstanceState(lineOfBusiness);
        updateInputParams();
        initializeDetailState();
        if (!this.hasTrackedScreenStartOrViewInit) {
            trackScreenStart();
            trackViewInit();
            this.hasTrackedScreenStartOrViewInit = true;
        }
        this.shoppingSurveyHandler.resetSurveyTrigger();
        loadComparePreferences();
    }

    public final void setSearchParameters(Integer adultCount, List<Integer> childList, DateRangeInput dates, Boolean shopWithPoints, Boolean clearDates) {
        LodgingSearchParams lodgingSearchParams;
        LocalDate localDate;
        LocalDate endDate;
        DateInput fc0VarM153200a;
        LocalDate localDate2;
        DateInput fc0VarM153201b;
        List<Integer> children = childList;
        UniversalDetailParams universalDetailParams = getShoppingStore().getUniversalDetailParams();
        LodgingDetailParams lodgingDetailParams = universalDetailParams instanceof LodgingDetailParams ? (LodgingDetailParams) universalDetailParams : null;
        if (lodgingDetailParams == null || (lodgingSearchParams = lodgingDetailParams.getLodgingSearchParams()) == null) {
            return;
        }
        if (dates != null && (fc0VarM153201b = dates.getStart()) != null && (startDate = UniversalSearchParamsKt.toLocalDate(fc0VarM153201b)) != null) {
            localDate = startDate;
        } else if (clearDates == null) {
            LocalDate startDate = lodgingSearchParams.getStartDate();
            localDate = startDate;
        } else {
            localDate = null;
        }
        if (dates == null || (fc0VarM153200a = dates.getEnd()) == null || (localDate2 = UniversalSearchParamsKt.toLocalDate(fc0VarM153200a)) == null) {
            endDate = clearDates == null ? lodgingSearchParams.getEndDate() : null;
        } else {
            endDate = localDate2;
        }
        Map mapM123589B = C41077t.m123589B(lodgingSearchParams.getAdultRoomsMap());
        if (adultCount != null) {
            mapM123589B.put(1, Integer.valueOf(adultCount.intValue()));
        }
        Unit unit = Unit.f159932a;
        Map mapM123589B2 = C41077t.m123589B(lodgingSearchParams.getChildrenRoomsMap());
        if (children != null) {
            mapM123589B2.put(1, children);
        }
        int iIntValue = adultCount != null ? adultCount.intValue() : lodgingSearchParams.getAdults();
        if (children == null) {
            children = lodgingSearchParams.getChildren();
        }
        LodgingDetailParams lodgingDetailParamsCopy$default = LodgingDetailParams.copy$default(lodgingDetailParams, null, null, null, LodgingSearchParams.copy$default(lodgingSearchParams, null, null, localDate, endDate, iIntValue, children, shopWithPoints != null ? shopWithPoints.booleanValue() : lodgingSearchParams.getShopWithPoints(), null, mapM123589B, mapM123589B2, null, null, null, null, null, null, null, null, null, null, null, null, null, 8387715, null), null, 23, null);
        getShoppingStore().setUniversalDetailParams(lodgingDetailParamsCopy$default);
        LodgingSearchParams lodgingSearchParams2 = lodgingDetailParamsCopy$default.getLodgingSearchParams();
        if (lodgingSearchParams2 != null) {
            getShoppingStore().updateSearchParams(lodgingSearchParams2);
        }
    }

    public static /* synthetic */ void getShoppingStore$annotations() {
    }

    public static /* synthetic */ void getTemplateId$annotations() {
    }
}
