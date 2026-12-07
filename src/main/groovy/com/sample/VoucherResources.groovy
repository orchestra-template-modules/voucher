package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class VoucherResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(VoucherResources)

    @Path("/voucher")
    static void voucher() {
        logger.info("Service voucher called")
    }
}
