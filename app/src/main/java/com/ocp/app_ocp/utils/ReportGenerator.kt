package com.ocp.app_ocp.utils

import com.ocp.app_ocp.model.Intervention

object ReportGenerator {

    fun generateReport(intervention: Intervention): String {

        return """
            Intervention Report
            
            ID: ${intervention.id}
            Date: ${intervention.date}
            Priority: ${intervention.priority}
            Status: ${intervention.status}
            
            Description:
            ${intervention.description}
        """.trimIndent()

    }
}